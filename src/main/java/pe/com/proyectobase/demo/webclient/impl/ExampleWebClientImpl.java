package pe.com.proyectobase.demo.webclient.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import pe.com.proyectobase.demo.business.exception.ErrorCodeBuilder;
import pe.com.proyectobase.demo.business.exception.ErrorConstant;
import pe.com.proyectobase.demo.model.AuditRequest;
import pe.com.proyectobase.demo.util.GlobalConstants;
import pe.com.proyectobase.demo.util.UtilsFunctions;
import pe.com.proyectobase.demo.webclient.ExampleWebClient;
import pe.com.proyectobase.demo.webclient.config.ApiSupportBaseConfig;
import pe.com.proyectobase.demo.webclient.exception.WebClientErrorCodes;
import pe.com.proyectobase.demo.webclient.exception.WebClientException;
import pe.com.proyectobase.demo.webclient.reqres.ExampleRequest;
import pe.com.proyectobase.demo.webclient.reqres.ExampleResponse;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

/**
 * <b>Class</b>:  <br/>
 * <b>Copyright</b>: 2026 Pacifico Seguros - Backend <br/>.
 *
 * @author 2026  Pacifico Seguros - Backend <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: JohnFernando SalazarPardo <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     February 12, 2026 Creación de Clase.
 *   </li>
 * </ul>
 */
@Slf4j
@RequiredArgsConstructor
@Repository
public class ExampleWebClientImpl implements ExampleWebClient {

  private final ApiSupportBaseConfig apiSupport;
  private final WebClient businessWebClient;

  private final WebClient exampleWebClient;

  @Override
  public Mono<ExampleResponse> findExample(Long id, AuditRequest audit) {
    return exampleWebClient
      .get()
      .uri(uriBuilder -> uriBuilder
              .path(apiSupport.getExample().get(GlobalConstants.URL_SUPPORT))
              .path("/brands")
              .build())
            .headers(headers -> {
              headers.addAll(UtilsFunctions.setHeadersNew(apiSupport.getExample(), audit));
              headers.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
            })
      .retrieve()
      .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> handleClientError(clientResponse, ErrorConstant.Type.FUNCTIONAL,
          ErrorConstant.Layer.SUPPORT, ErrorConstant.FunctionalComponent.VALIDATION, WebClientErrorCodes.GENERIC_ERROR)
      )
      .onStatus(HttpStatusCode::is5xxServerError, clientResponse -> handleClientError(clientResponse, ErrorConstant.Type.SYSTEM,
          ErrorConstant.Layer.GENERIC, ErrorConstant.FunctionalComponent.GENERIC, WebClientErrorCodes.GENERIC_ERROR)
      )
      .bodyToMono(ExampleResponse.class)
      .log();
  }

  @Override
  public Mono<ExampleResponse> createExample(ExampleRequest request) {
    return exampleWebClient
      .post()
      .uri("/example/{id}", request.getId())
      .bodyValue(request)
      .headers(httpHeaders -> {
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.set(GlobalConstants.SUBSCRIPTION_KEY, GlobalConstants.CONFIG_SUBSCRIPTION_KEY);
      })
      .retrieve()
      .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> handleClientError(clientResponse, ErrorConstant.Type.FUNCTIONAL,
          ErrorConstant.Layer.SUPPORT, ErrorConstant.FunctionalComponent.VALIDATION, WebClientErrorCodes.GENERIC_ERROR)
      )
      .onStatus(HttpStatusCode::is5xxServerError, clientResponse -> handleClientError(clientResponse, ErrorConstant.Type.SYSTEM,
          ErrorConstant.Layer.GENERIC, ErrorConstant.FunctionalComponent.GENERIC, WebClientErrorCodes.GENERIC_ERROR)
      )
      .bodyToMono(ExampleResponse.class)
      .log();
  }

  private Mono<Throwable> handleClientError(ClientResponse clientResponse, ErrorConstant.Type errorType,
      ErrorConstant.Layer errorLayer, ErrorConstant.FunctionalComponent errorFunctionalComponent, WebClientErrorCodes errorCode) {
    clientResponse.bodyToMono(String.class)
        .publishOn(Schedulers.boundedElastic())
        .subscribe(log::error);
    String code = ErrorCodeBuilder.getErrorCode(errorType, errorLayer, errorFunctionalComponent, errorCode.getCode());
    String type = errorType.getDescription();
    return Mono.error(WebClientException.createException(code, type, (HttpStatus) clientResponse.statusCode(), errorCode));
  }

}
