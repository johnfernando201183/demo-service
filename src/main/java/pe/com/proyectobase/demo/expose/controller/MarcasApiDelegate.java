package pe.com.proyectobase.demo.expose.controller;

import org.springframework.web.server.ServerWebExchange;
import pe.com.proyectobase.demo.expose.schema.DatosMarca;
import reactor.core.publisher.Mono;
import jakarta.validation.constraints.*;

/**
 * A delegate to be called by the {@link MarcasApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */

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
public interface MarcasApiDelegate {

  /**
   * GET /marcas : Devuelve la marcas de vehiculos
   * Descripción detallada de la operación.
   *
   * @param transaccionId            Permite rastrear la petición en caso de ser necesario, es el ID de correlación de la petición. Para generarlo usar :UUID.randomUUID() (required)
   * @param aplicacionId             Se refiere al identificador único de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  &lt;a href&#x3D;\&quot;https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc&#x3D;%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&amp;file&#x3D;Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&amp;action&#x3D;default&amp;mobileredirect&#x3D;true&amp;cid&#x3D;d4922cf3-ef8b-4d7f-9020-cb9330e5b622\&quot;&gt;Inventario de Aplicaciones&lt;/a&gt;. En caso de no estarlo, se debe coordinar con el Arquitecto. (required)
   * @param nombreAplicacion         Se refiere al nombre de la aplicación que está consumiento la API. La aplicación debe estar registrada en el  &lt;a href&#x3D;\&quot;https://pacificocia.sharepoint.com/:x:/r/sites/CoE_Arquitectura_CSC/_layouts/15/doc2.aspx?sourcedoc&#x3D;%7BAE85AD75-EDBB-4275-98D1-B62D682EC82F%7D&amp;file&#x3D;Inventario%20de%20Aplicaciones%20PAC%C3%8DFICO%20-%20PRIMAAFP.xlsx&amp;action&#x3D;default&amp;mobileredirect&#x3D;true&amp;cid&#x3D;d4922cf3-ef8b-4d7f-9020-cb9330e5b622\&quot;&gt;Inventario de Aplicaciones&lt;/a&gt;. En caso de no estarlo, se debe coordinar con el Arquitecto. (required)
   * @param usuarioConsumidorId      Se refiere al usuario que realiza la acción. Si no se tiene el usuario debe tener el valor de ANONIMO. (required)
   * @param nombreServicioConsumidor Se refiere al nombre único de microservicio del consumidor. (required)
   * @param ocpApimSubscriptionKey   Clave de suscripción de APIM Azure. (required)
   * @param tokenSeguridad           Para identificar al usuario después de un inicio de sesión exitoso y acceder a recursos protegidos. Para APIs de Canal. (optional)
   * @return Marca Obtenida con exito. (status code 200)
   * or Bad Request (status code 400)
   * or Not Found (status code 404)
   * or Internal server error (status code 500)
   * @see MarcasApi#obtenerMarcas
   */
  Mono<DatosMarca> obtenerMarcas(String transaccionId,
                                 String aplicacionId,
                                 String nombreAplicacion,
                                 String usuarioConsumidorId,
                                 String nombreServicioConsumidor,
                                 String ocpApimSubscriptionKey,
                                 String tokenSeguridad,
                                 ServerWebExchange exchange);

}
