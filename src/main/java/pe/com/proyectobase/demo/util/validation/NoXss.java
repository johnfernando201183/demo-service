package pe.com.proyectobase.demo.util.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * <b>Interface</b>: NoXss <br/>
 * <b>Copyright</b>: 2024 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2024  Pacifico Seguros - La Chakra
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Pabel Bautista <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     January 9, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */
@Documented
@Constraint(validatedBy = NoXssValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface NoXss {

  /**
   * Mensaje de error.
   * @return String
   */
  String message() default "Contiene caracteres no válidos que podrían representar un riesgo de seguridad";

  /**
   * Definicion de grupos.
   * @return Class<?>[]
   */
  Class<?>[] groups() default {};

  /**
   * Definicion de payload.
   * @return Class<? extends Payload>[]
   */
  Class<? extends Payload>[] payload() default {};
}
