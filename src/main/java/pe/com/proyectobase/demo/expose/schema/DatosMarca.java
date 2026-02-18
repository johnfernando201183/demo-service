package pe.com.proyectobase.demo.expose.schema;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;

/**
 * <b>Class</b>: DatosMarca <br/>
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

public class DatosMarca implements Serializable {

  private static final long serialVersionUID = 1L;

  @Valid
  private List<@Valid MarcaRecurso> datos = new ArrayList<>();

  public DatosMarca datos(List<@Valid MarcaRecurso> datos) {
    this.datos = datos;
    return this;
  }

  public DatosMarca adddatosItem(MarcaRecurso datosItem) {
    if (this.datos == null) {
      this.datos = new ArrayList<>();
    }
    this.datos.add(datosItem);
    return this;
  }

  /**
   * Get datos
   * @return datos
  */
  @Valid 
  @Schema(name = "datos", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("datos")
  public List<@Valid MarcaRecurso> getDatos() {
    return datos;
  }

  public void setDatos(List<@Valid MarcaRecurso> datos) {
    this.datos = datos;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DatosMarca datosMarca = (DatosMarca) o;
    return Objects.equals(this.datos, datosMarca.datos);
  }

  @Override
  public int hashCode() {
    return Objects.hash(datos);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DatosMarca {\n");
    sb.append("    datos: ").append(toIndentedString(datos)).append("\n");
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

