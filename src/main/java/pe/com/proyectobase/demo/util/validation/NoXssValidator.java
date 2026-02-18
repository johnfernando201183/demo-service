package pe.com.proyectobase.demo.util.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.regex.Pattern;

/**
 * <b>Class</b>: NoXssValidator <br/>
 * <b>Copyright</b>: 2025 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2025  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Pabel Bautista <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     July 9, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */
@Slf4j
public class NoXssValidator implements ConstraintValidator<NoXss, String> {

  // Patrón para detectar caracteres peligrosos de XSS
  private static final Pattern XSS_PATTERN = Pattern.compile(
      "(?i)<script[^>]*>.*?</script>|javascript:|on\\w+\\s*=|<[^>]*>|['\"\\x00-\\x1F\\x7F]",
      Pattern.CASE_INSENSITIVE | Pattern.DOTALL
  );

  @Override
  public void initialize(NoXss constraintAnnotation) {
    // No hay inicialización específica necesaria
  }

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    // Si el valor es null o vacío, se considera válido (usar @NotNull/@NotEmpty para esos casos)
    if (!StringUtils.hasText(value)) {
      return true;
    }

    // Verificar si contiene patrones XSS
    boolean isValid = !containsXssPatterns(value);

    if (!isValid) {
      log.warn("Valor rechazado por contener patrones XSS: {}", HeaderValidator.sanitizeForLog(value));
    }

    return isValid;
  }

  /**
   * Detecta patrones XSS en el texto.
   */
  private boolean containsXssPatterns(String input) {
    return XSS_PATTERN.matcher(input).find();
  }
}
