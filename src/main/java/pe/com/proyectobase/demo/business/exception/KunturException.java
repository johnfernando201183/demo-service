package pe.com.proyectobase.demo.business.exception;

import lombok.Generated;
import org.springframework.http.HttpStatus;

import java.util.List;

/**
 * <b>Class</b>: KunturException <br/>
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

public class KunturException extends Exception {
  private HttpStatus httpStatus;
  private String id;
  private String code;
  private String type;
  private ErrorConstant.Category category;
  private String description;
  private String externalDescription;
  private String legacyCode;
  private List<String> errors;

  @Generated
  public HttpStatus getHttpStatus() {
    return this.httpStatus;
  }

  @Generated
  public String getId() {
    return this.id;
  }

  @Generated
  public String getCode() {
    return this.code;
  }

  @Generated
  public String getType() {
    return this.type;
  }

  @Generated
  public ErrorConstant.Category getCategory() {
    return this.category;
  }

  @Generated
  public String getDescription() {
    return this.description;
  }

  @Generated
  public String getExternalDescription() {
    return this.externalDescription;
  }

  @Generated
  public String getLegacyCode() {
    return this.legacyCode;
  }

  @Generated
  public List<String> getErrors() {
    return this.errors;
  }

  @Generated
  public void setHttpStatus(final HttpStatus httpStatus) {
    this.httpStatus = httpStatus;
  }

  @Generated
  public void setId(final String id) {
    this.id = id;
  }

  @Generated
  public void setCode(final String code) {
    this.code = code;
  }

  @Generated
  public void setType(final String type) {
    this.type = type;
  }

  @Generated
  public void setCategory(final ErrorConstant.Category category) {
    this.category = category;
  }

  @Generated
  public void setDescription(final String description) {
    this.description = description;
  }

  @Generated
  public void setExternalDescription(final String externalDescription) {
    this.externalDescription = externalDescription;
  }

  @Generated
  public void setLegacyCode(final String legacyCode) {
    this.legacyCode = legacyCode;
  }

  @Generated
  public void setErrors(final List<String> errors) {
    this.errors = errors;
  }

  @Generated
  public KunturException(final HttpStatus httpStatus, final String id, final String code, final String type, final ErrorConstant.Category category, final String description, final String externalDescription, final String legacyCode, final List<String> errors) {
    this.httpStatus = httpStatus;
    this.id = id;
    this.code = code;
    this.type = type;
    this.category = category;
    this.description = description;
    this.externalDescription = externalDescription;
    this.legacyCode = legacyCode;
    this.errors = errors;
  }

  @Generated
  public KunturException() {
  }
}