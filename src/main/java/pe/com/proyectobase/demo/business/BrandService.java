package pe.com.proyectobase.demo.business;

import pe.com.proyectobase.demo.model.BrandListResponse;
import reactor.core.publisher.Mono;

/**
 * <b>Class</b>: BrandService <br/>
 * <b>Copyright</b>: 2023 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2023  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soaint Peru SAC <br/>
 * <u>Developed by</u>: Carlos Valenzuela <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     August 18, 2023 Creación de Clase.
 *   </li>
 * </ul>
 */
public interface BrandService {

  Mono<BrandListResponse> getBrand();

}
