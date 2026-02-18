package pe.com.proyectobase.demo.business.exception;

import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;

import java.io.Serial;
import java.util.List;

/**
 * <b>Class</b>: BusinessException <br/>
 * <b>Copyright</b>: 2025 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2025  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: Pabel Bautista <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     January 9, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */
@Slf4j
public class BusinessException extends KunturException {

  @Serial
  private static final long serialVersionUID = 6088136638885458888L;

  @Builder
  public BusinessException(HttpStatus httpStatus, String code, String description, String type,
                           String externalDescription, String legacyCode, List<String> errors) {
    super(httpStatus, null, code, String.valueOf(type), null, description, externalDescription, legacyCode, errors);
  }

  /**
   * createException.
   *
   * @param httpStatus is status.
   * @return BusinessException
   */
  public static BusinessException createException(final HttpStatus httpStatus, final BusinessErrorCodes businessErrorCodes) {
    return createException(httpStatus, businessErrorCodes, null);
  }

  /**
   * createException.
   *
   * @param httpStatus is status.
   * @return BusinessException
   */
  public static BusinessException createException(final HttpStatus httpStatus,
                                                  final BusinessErrorCodes businessErrorCodes,
                                                  final Object error) {
    return BusinessException.builder()
        .httpStatus(httpStatus == null ? HttpStatus.INTERNAL_SERVER_ERROR : httpStatus)
        .code(businessErrorCodes.getCode())
        .description(StringUtils.isEmpty(String.valueOf(error)) ? businessErrorCodes.getDescription()
            : String.format(businessErrorCodes.getDescription(), error))
        .type(businessErrorCodes.getType())
        .build();
  }
}
