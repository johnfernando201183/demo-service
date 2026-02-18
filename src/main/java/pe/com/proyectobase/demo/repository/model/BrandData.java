package pe.com.proyectobase.demo.repository.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

/**
 * <b>Class</b>: BrandData <br/>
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
@AllArgsConstructor
@Builder
@Getter
@NoArgsConstructor
@Setter
@ToString
@Entity
@Table(name = "MARCA_VEH_AX", schema = "UAUTOS00")
public class BrandData implements Serializable {

  private static final long serialVersionUID = -741955694887656982L;

  @Id
  @Column(name = "CODMARCA")
  private String codMarca;

  @Column(name = "DESCMARCA")
  private String desMarca;

  @Column(name = "CODMARCAPESEG")
  private String codMarcaApeSeg;
}
