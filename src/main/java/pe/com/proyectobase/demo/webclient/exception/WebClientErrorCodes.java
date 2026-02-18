package pe.com.proyectobase.demo.webclient.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pe.com.proyectobase.demo.util.GlobalConstants;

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
@Getter
@AllArgsConstructor
public enum WebClientErrorCodes {
  GENERIC_ERROR("001", GlobalConstants.LABEL_WEBCLIENT_ERROR, "fallo comunicación con API externa");

  private String code;
  private String title;
  private String description;
}
