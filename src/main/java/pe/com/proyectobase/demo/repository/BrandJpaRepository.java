package pe.com.proyectobase.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.com.proyectobase.demo.repository.model.BrandData;

/**
 * <b>Class</b>: BrandJpaRepository <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2024  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soaint Peru SAC <br/>
 * <u>Developed by</u>: Carlos Valenzuela <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     July 12, 2024 Creación de Clase.
 *   </li>
 * </ul>
 */
public interface BrandJpaRepository extends JpaRepository<BrandData, String> {

}
