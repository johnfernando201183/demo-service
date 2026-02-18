package pe.com.proyectobase.demo.webclient;

import pe.com.proyectobase.demo.model.AuditRequest;
import pe.com.proyectobase.demo.webclient.reqres.ExampleRequest;
import pe.com.proyectobase.demo.webclient.reqres.ExampleResponse;
import reactor.core.publisher.Mono;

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
public interface ExampleWebClient {

  Mono<ExampleResponse> findExample(Long id, AuditRequest audit);

  Mono<ExampleResponse> createExample(ExampleRequest request);

}
