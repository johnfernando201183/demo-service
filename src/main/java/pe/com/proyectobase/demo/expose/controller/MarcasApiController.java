package pe.com.proyectobase.demo.expose.controller;

import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.server.ServerWebExchange;
import pe.com.proyectobase.demo.expose.schema.DatosMarca;
import reactor.core.publisher.Mono;
import jakarta.validation.constraints.*;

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
@RestController
public class MarcasApiController implements MarcasApi {

  private final MarcasApiDelegate delegate;

  public MarcasApiController(@Autowired(required = false) MarcasApiDelegate delegate) {
    this.delegate = delegate;
  }
  
  public MarcasApiDelegate getDelegate() {
    return delegate;
  }
    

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
    * @see MarcasApi#obtenerMarcas
    */
  public Mono<DatosMarca> obtenerMarcas(@NotNull @Parameter(name = "Transaccion-Id", description = "Permite rastrear la petición en caso de ser necesario, es el ID de correlación de la petición. Para generarlo usar :UUID.randomUUID()", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Transaccion-Id", required = true) String transaccionId,
                                        @NotNull @Parameter(name = "Aplicacion-Id", description = "Se refiere al identificador único de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  <a href=\"https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc=%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&file=Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&action=default&mobileredirect=true&cid=d4922cf3-ef8b-4d7f-9020-cb9330e5b622\">Inventario de Aplicaciones</a>. En caso de no estarlo, se debe coordinar con el Arquitecto.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Aplicacion-Id", required = true) String aplicacionId,
                                        @NotNull @Parameter(name = "Nombre-Aplicacion", description = "Se refiere al nombre de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  <a href=\"https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc=%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&file=Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&action=default&mobileredirect=true&cid=d4922cf3-ef8b-4d7f-9020-cb9330e5b622\">Inventario de Aplicaciones</a>. En caso de no estarlo, se debe coordinar con el Arquitecto.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Nombre-Aplicacion", required = true) String nombreAplicacion,
                                        @NotNull @Parameter(name = "Usuario-Consumidor-Id", description = "Se refiere al usuario que realiza la acción. Si no se tiene el usuario debe tener el valor de ANONIMO.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Usuario-Consumidor-Id", required = true) String usuarioConsumidorId,
                                        @NotNull @Parameter(name = "Nombre-Servicio-Consumidor", description = "Se refiere al nombre único de microservicio del consumidor.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Nombre-Servicio-Consumidor", required = true) String nombreServicioConsumidor,
                                        @NotNull @Parameter(name = "Ocp-Apim-Subscription-Key", description = "Clave de suscripción de APIM Azure.", required = true, in = ParameterIn.HEADER) @RequestHeader(value = "Ocp-Apim-Subscription-Key", required = true) String ocpApimSubscriptionKey,
                                        @Parameter(name = "Token-Seguridad", description = "Para identificar al usuario después de un inicio de sesión exitoso y acceder a recursos protegidos. Para APIs de Canal.", in = ParameterIn.HEADER) @RequestHeader(value = "Token-Seguridad", required = false) String tokenSeguridad,
                                        final ServerWebExchange exchange
  ) {
    return getDelegate().obtenerMarcas(transaccionId, aplicacionId, nombreAplicacion, usuarioConsumidorId, nombreServicioConsumidor, ocpApimSubscriptionKey, tokenSeguridad, exchange);
  }

}
