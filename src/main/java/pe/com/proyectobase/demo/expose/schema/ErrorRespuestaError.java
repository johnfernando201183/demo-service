package pe.com.proyectobase.demo.expose.schema;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.util.Objects;

/**
 * <b>Class</b>: ErrorRespuestaError <br/>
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

@JsonTypeName("ErrorRespuesta_error")
public class ErrorRespuestaError implements Serializable {

  private static final long serialVersionUID = 1L;

  /**
   * Tipo de error (funcional o de sistema)
   */
  public enum TipoEnum {
    FUNCIONAL("FUNCIONAL"),
    
    SISTEMA("SISTEMA");

    private String value;

    TipoEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static TipoEnum fromValue(String value) {
      for (TipoEnum b : TipoEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private TipoEnum tipo;

  private String codigo;

  private String mensaje;

  public ErrorRespuestaError tipo(TipoEnum tipo) {
    this.tipo = tipo;
    return this;
  }

  /**
   * Tipo de error (funcional o de sistema)
   * @return tipo
  */
  
  @Schema(name = "tipo", example = "SISTEMA", description = "Tipo de error (funcional o de sistema)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("tipo")
  public TipoEnum getTipo() {
    return tipo;
  }

  public void setTipo(TipoEnum tipo) {
    this.tipo = tipo;
  }

  public ErrorRespuestaError codigo(String codigo) {
    this.codigo = codigo;
    return this;
  }

  /**
   * Código que identifica el error según nomenclatura establecida
   * @return codigo
  */
  
  @Schema(name = "codigo", example = "SNE-BS-001", description = "Código que identifica el error según nomenclatura establecida", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("codigo")
  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public ErrorRespuestaError mensaje(String mensaje) {
    this.mensaje = mensaje;
    return this;
  }

  /**
   * Mensaje descriptivo del error
   * @return mensaje
  */
  
  @Schema(name = "mensaje", example = "ERROR DE SISTEMA [Error en la comunicación de los componentes del sistema]", description = "Mensaje descriptivo del error", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("mensaje")
  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorRespuestaError errorRespuestaError = (ErrorRespuestaError) o;
    return Objects.equals(this.tipo, errorRespuestaError.tipo) &&
        Objects.equals(this.codigo, errorRespuestaError.codigo) &&
        Objects.equals(this.mensaje, errorRespuestaError.mensaje);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tipo, codigo, mensaje);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorRespuestaError {\n");
    sb.append("    tipo: ").append(toIndentedString(tipo)).append("\n");
    sb.append("    codigo: ").append(toIndentedString(codigo)).append("\n");
    sb.append("    mensaje: ").append(toIndentedString(mensaje)).append("\n");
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

