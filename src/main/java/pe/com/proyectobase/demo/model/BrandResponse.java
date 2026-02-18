package pe.com.proyectobase.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

/**
 * <b>Class</b>: BrandResponse <br/>
 * <b>Copyright</b>: 2023 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2023  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soaint Peru SAC <br/>
 * <u>Developed by</u>: Carlos Valenzuela <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     August 17, 2023 Creación de Clase.
 *   </li>
 * </ul>
 */

@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BrandResponse implements Serializable {

  private static final long serialVersionUID = 7802313332902335025L;

  private String codMarca;
  private String desMarca;
  private String codMarcaApeSeg;

}
