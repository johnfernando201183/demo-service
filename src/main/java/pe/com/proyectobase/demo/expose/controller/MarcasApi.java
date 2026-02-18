package pe.com.proyectobase.demo.expose.controller;


import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ServerWebExchange;
import pe.com.proyectobase.demo.expose.schema.DatosMarca;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuesta400;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuesta404;
import pe.com.proyectobase.demo.expose.schema.ErrorRespuesta500;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.http.codec.multipart.Part;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;

/**
 * <b>Class</b>: MarcasApi <br/>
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
@Validated
@RestController
@Tag(name = "GestionVehiculo", description = "the GestionVehiculo API")
public interface MarcasApi {

  /**
    * GET /marcas : Devuelve la marcas de vehiculos
    * Descripción detallada de la operación.
    *
    * @param transaccionId Permite rastrear la petición en caso de ser necesario, es el ID de correlación de la petición. Para generarlo usar :UUID.randomUUID() (required)
    * @param aplicacionId Se refiere al identificador único de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  &lt;a href&#x3D;\&quot;https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc&#x3D;%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&amp;file&#x3D;Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&amp;action&#x3D;default&amp;mobileredirect&#x3D;true&amp;cid&#x3D;d4922cf3-ef8b-4d7f-9020-cb9330e5b622\&quot;&gt;Inventario de Aplicaciones&lt;/a&gt;. En caso de no estarlo, se debe coordinar con el Arquitecto. (required)
    * @param nombreAplicacion Se refiere al nombre de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  &lt;a href&#x3D;\&quot;https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc&#x3D;%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&amp;file&#x3D;Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&amp;action&#x3D;default&amp;mobileredirect&#x3D;true&amp;cid&#x3D;d4922cf3-ef8b-4d7f-9020-cb9330e5b622\&quot;&gt;Inventario de Aplicaciones&lt;/a&gt;. En caso de no estarlo, se debe coordinar con el Arquitecto. (required)
    * @param usuarioConsumidorId Se refiere al usuario que realiza la acción. Si no se tiene el usuario debe tener el valor de ANONIMO. (required)
    * @param nombreServicioConsumidor Se refiere al nombre único de microservicio del consumidor. (required)
    * @param ocpApimSubscriptionKey Clave de suscripción de APIM Azure. (required)
    * @param tokenSeguridad Para identificar al usuario después de un inicio de sesión exitoso y acceder a recursos protegidos. Para APIs de Canal. (optional)
    * @return Marca Obtenida con exito. (status code 200)
    *         or Bad Request (status code 400)
    *         or Not Found (status code 404)
    *         or Internal server error (status code 500)
    */
  @Operation(
      operationId = "obtenerMarcas",
      summary = "Devuelve la marcas de vehiculos",
      description = "Descripción detallada de la operación.",
      tags = { "GestionVehiculo" },
      responses = {
          @ApiResponse(responseCode = "200", description = "Marca Obtenida con exito.", content = {
              @Content(mediaType = "application/json", schema = @Schema(implementation = DatosMarca.class))
          }),
          @ApiResponse(responseCode = "400", description = "Bad Request", content = {
              @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorRespuesta400.class))
          }),
          @ApiResponse(responseCode = "404", description = "Not Found", content = {
              @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorRespuesta404.class))
          }),
          @ApiResponse(responseCode = "500", description = "Internal server error", content = {
              @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorRespuesta500.class))
          })
      },
      security = {
          @SecurityRequirement(name = "TokenJWT"),
          @SecurityRequirement(name = "ApiKey")
      }
  )
  @RequestMapping(
      method = RequestMethod.GET,
      value = "/marcas",
      produces = { "application/json" }
  )
  @ResponseStatus(HttpStatus.OK)
  Mono<DatosMarca> obtenerMarcas(
      @NotNull @Parameter(name = "Transaccion-Id", description = "Permite rastrear la petición en caso de ser necesario, es el ID de correlación de la petición. Para generarlo usar :UUID.randomUUID()", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Transaccion-Id", required = true) String transaccionId,
      @NotNull @Parameter(name = "Aplicacion-Id", description = "Se refiere al identificador único de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  <a href=\"https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc=%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&file=Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&action=default&mobileredirect=true&cid=d4922cf3-ef8b-4d7f-9020-cb9330e5b622\">Inventario de Aplicaciones</a>. En caso de no estarlo, se debe coordinar con el Arquitecto.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Aplicacion-Id", required = true) String aplicacionId,
      @NotNull @Parameter(name = "Nombre-Aplicacion", description = "Se refiere al nombre de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  <a href=\"https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc=%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&file=Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&action=default&mobileredirect=true&cid=d4922cf3-ef8b-4d7f-9020-cb9330e5b622\">Inventario de Aplicaciones</a>. En caso de no estarlo, se debe coordinar con el Arquitecto.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Nombre-Aplicacion", required = true) String nombreAplicacion,
      @NotNull @Parameter(name = "Usuario-Consumidor-Id", description = "Se refiere al usuario que realiza la acción. Si no se tiene el usuario debe tener el valor de ANONIMO.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Usuario-Consumidor-Id", required = true) String usuarioConsumidorId,
      @NotNull @Parameter(name = "Nombre-Servicio-Consumidor", description = "Se refiere al nombre único de microservicio del consumidor.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Nombre-Servicio-Consumidor", required = true) String nombreServicioConsumidor,
      @NotNull @Parameter(name = "Ocp-Apim-Subscription-Key", description = "Clave de suscripción de APIM Azure.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Ocp-Apim-Subscription-Key", required = true) String ocpApimSubscriptionKey,
      @Parameter(name = "Token-Seguridad", description = "Para identificar al usuario después de un inicio de sesión exitoso y acceder a recursos protegidos. Para APIs de Canal.", in = ParameterIn.HEADER) @RequestHeader(value = "Token-Seguridad", required = false) String tokenSeguridad,
      @Parameter(hidden = true) final ServerWebExchange exchange
  );

}
