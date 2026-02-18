package pe.com.proyectobase.demo.webclient.reqres;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExampleRequest implements Serializable {

  private static final long serialVersionUID = 1L;

  private Long id;

  @JsonProperty("atributo")
  private String attibute;

}
