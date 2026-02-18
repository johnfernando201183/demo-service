package pe.com.proyectobase.demo.webclient.config;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

/**
 * <b>Class</b>: ApiSupportBaseConfig <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2024  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Diego Diaz <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     May 6, 2024 Creacion de Clase.
 *   </li>
 * </ul>
 */
@Setter
@Getter
public class ApiSupportBaseConfig {
  private String hostname;
  private Map<String, String> example;

}
