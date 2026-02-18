package pe.com.proyectobase.demo.model;

import lombok.*;

import java.io.Serializable;
import java.util.List;

/**
 * <b>Class</b>: BrandResponse <br/>
 * <b>Copyright</b>: 2026 Pacifico Seguros - Soaint <br/>.
 *
 * @author 2026  Pacifico Seguros - Soaint <br/>
 * <u>Service Provider</u>: Soaint <br/>
 * <u>Developed by</u>: John Salazar <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     17/02/2026 Creación de Clase.
 *   </li>
 * </ul>
 */
@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BrandListResponse implements Serializable {

  private static final long serialVersionUID = 7802313311102335025L;

  private List<BrandResponse> brandResponse;
}
