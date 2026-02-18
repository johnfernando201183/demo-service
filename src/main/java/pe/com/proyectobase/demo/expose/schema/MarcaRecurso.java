package pe.com.proyectobase.demo.expose.schema;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;

/**
 * <b>Class</b>: MarcaRecurso <br/>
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

@Schema(name = "MarcaRecurso", description = "Información de personas")
public class MarcaRecurso implements Serializable {

  private static final long serialVersionUID = 1L;

  private String codMarca;

  private String codMarcaApeSeg;

  private String desMarca;

  public MarcaRecurso codMarca(String codMarca) {
    this.codMarca = codMarca;
    return this;
  }

  /**
   * Identificador único de marca
   * @return codMarca
  */
  
  @Schema(name = "codMarca", example = "00000HD", description = "Identificador único de marca", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("codMarca")
  public String getCodMarca() {
    return codMarca;
  }

  public void setCodMarca(String codMarca) {
    this.codMarca = codMarca;
  }

  public MarcaRecurso codMarcaApeSeg(String codMarcaApeSeg) {
    this.codMarcaApeSeg = codMarcaApeSeg;
    return this;
  }

  /**
   * codigo de marca apeseg
   * @return codMarcaApeSeg
  */
  
  @Schema(name = "codMarcaApeSeg", example = "00000000000027", description = "codigo de marca apeseg", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("codMarcaApeSeg")
  public String getCodMarcaApeSeg() {
    return codMarcaApeSeg;
  }

  public void setCodMarcaApeSeg(String codMarcaApeSeg) {
    this.codMarcaApeSeg = codMarcaApeSeg;
  }

  public MarcaRecurso desMarca(String desMarca) {
    this.desMarca = desMarca;
    return this;
  }

  /**
   * descripcion marca
   * @return desMarca
  */
  
  @Schema(name = "desMarca", example = "TOYOTA", description = "descripcion marca", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("desMarca")
  public String getDesMarca() {
    return desMarca;
  }

  public void setDesMarca(String desMarca) {
    this.desMarca = desMarca;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MarcaRecurso marcaRecurso = (MarcaRecurso) o;
    return Objects.equals(this.codMarca, marcaRecurso.codMarca) &&
        Objects.equals(this.codMarcaApeSeg, marcaRecurso.codMarcaApeSeg) &&
        Objects.equals(this.desMarca, marcaRecurso.desMarca);
  }

  @Override
  public int hashCode() {
    return Objects.hash(codMarca, codMarcaApeSeg, desMarca);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MarcaRecurso {\n");
    sb.append("    codMarca: ").append(toIndentedString(codMarca)).append("\n");
    sb.append("    codMarcaApeSeg: ").append(toIndentedString(codMarcaApeSeg)).append("\n");
    sb.append("    desMarca: ").append(toIndentedString(desMarca)).append("\n");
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

