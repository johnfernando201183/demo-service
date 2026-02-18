package pe.com.proyectobase.demo.model;

import lombok.*;

/**
 * <b>Class</b>: AuditRequest <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - Teamsoft <br/>.
 *
 * @author 2024  Pacifico Seguros - Teamsoft <br/>
 * <u>Service Provider</u>: Teamsoft <br/>
 * <u>Developed by</u>: JOR <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     10/07/2024 Creación de Clase.
 *   </li>
 * </ul>
 */
@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AuditRequest {
  private String transactionId;
  private String applicationId;
  private String applicationName;
  private String consumerUserId;
  private String consumerServiceName;
}
