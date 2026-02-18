package pe.com.proyectobase.demo.webclient.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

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
@Configuration
public class WebClientConfig {

  @Value("${api.support.base.example.url}")
  private String apiSupportBaseExampleUrl;

  /**
   * This method is used to construct properties.
   *
   * @return ApiSupportBaseConfig
   */
  @Bean
  @ConfigurationProperties(prefix = "api.support.base")
  public ApiSupportBaseConfig apiSupportBaseConfig() {
    return new ApiSupportBaseConfig();
  }

  /**
   * This method is used to get brandWebClient.
   *
   * @param webClientBuilder WebClient builder
   * @return WebClient
   */
  @Bean(name = "businessWebClient")
  public WebClient businessWebClient(WebClient.Builder webClientBuilder) {
    return webClientBuilder
            .baseUrl(apiSupportBaseConfig().getHostname())
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build();
  }
  
}
