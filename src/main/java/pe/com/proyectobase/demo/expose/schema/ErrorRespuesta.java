package pe.com.proyectobase.demo.expose.schema;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;

import java.io.Serializable;
import java.util.Objects;

/**
 * <b>Class</b>: ErrorRespuesta <br/>
 * <b>Copyright</b>: 2025 Pacifico Seguros - Backend <br/>.
 *
 * @author 2025  Pacifico Seguros - Backend <br/>
 * <u>Service Provider</u>: Soluciones Digitales <br/>
 * <u>Developed by</u>: jquispegpacifico <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     December 1, 2025 Creación de Clase.
 *   </li>
 * </ul>
 */

public class ErrorRespuesta implements Serializable {

  private static final long serialVersionUID = 1L;

  private ErrorRespuestaError error;

  public ErrorRespuesta error(ErrorRespuestaError error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
  */
  @Valid 
  @Schema(name = "error", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error")
  public ErrorRespuestaError getError() {
    return error;
  }

  public void setError(ErrorRespuestaError error) {
    this.error = error;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorRespuesta errorRespuesta = (ErrorRespuesta) o;
    return Objects.equals(this.error, errorRespuesta.error);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorRespuesta {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

