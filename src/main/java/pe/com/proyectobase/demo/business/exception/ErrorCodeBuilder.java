package pe.com.proyectobase.demo.business.exception;

/**
 * <b>Class</b>: ErrorCodeBuilder <br/>
 * <b>Copyright</b>: 2026 Pacifico Seguros - Soaint <br/>.
 *
 * @author 2026  Pacifico Seguros - Soaint <br/>
 * <u>Service Provider</u>: Soaint <br/>
 * <u>Developed by</u>: John Salazar <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     16/02/2026 Creación de Clase.
 *   </li>
 * </ul>
 */
public final class ErrorCodeBuilder {
  private ErrorCodeBuilder() {
  }

  public static String getErrorCode(ErrorConstant.Type type, ErrorConstant.Layer layer, ErrorConstant.SystemComponent component, String errorNumber) {
    String var10000 = type.getPrefix();
    return var10000 + layer.getPrefix() + "-" + component.getSuffix() + "-" + errorNumber;
  }

  public static String getErrorCode(ErrorConstant.Type type, ErrorConstant.Layer layer, ErrorConstant.FunctionalComponent component, String errorNumber) {
    String var10000 = type.getPrefix();
    return var10000 + layer.getPrefix() + "-" + component.getSuffix() + "-" + errorNumber;
  }
}