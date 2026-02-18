package pe.com.proyectobase.demo.business.exception;

import lombok.Generated;

/**
 * <b>Class</b>: ErrorConstant <br/>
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
public interface ErrorConstant {
  public static enum Type {
    SYSTEM("SISTEMA", "S"),
    FUNCTIONAL("FUNCIONAL", "F");

    private final String description;
    private final String prefix;

    @Generated
    public String getDescription() {
      return this.description;
    }

    @Generated
    public String getPrefix() {
      return this.prefix;
    }

    @Generated
    private Type(final String description, final String prefix) {
      this.description = description;
      this.prefix = prefix;
    }
  }

  public static enum Category {
    INFO,
    DEBUG,
    WARN,
    FATAL,
    ERROR;
  }

  public static enum Layer {
    CHANNEL("CL"),
    BUSINESS("NL"),
    SUPPORT("SL"),
    GENERIC("GL");

    private final String prefix;

    @Generated
    public String getPrefix() {
      return this.prefix;
    }

    @Generated
    private Layer(final String prefix) {
      this.prefix = prefix;
    }
  }

  public static enum SystemComponent {
    DATABASE("BD"),
    LEGACY_APPLICATION("AL"),
    THIRD_PARTY_APPLICATION("AT"),
    CHANNEL("CC"),
    BUSINESS("NC"),
    SUPPORT("SC"),
    MICROSERVICE("MS"),
    TRANSFORMATION("TS"),
    VALIDATION("VS");

    private final String suffix;

    @Generated
    public String getSuffix() {
      return this.suffix;
    }

    @Generated
    private SystemComponent(final String suffix) {
      this.suffix = suffix;
    }
  }

  public static enum FunctionalComponent {
    VALIDATION("VF"),
    FORMAT("FE"),
    TRANSFORMATION("TF"),
    GENERIC("GN"),
    GUIDEWIRE("GW"),
    DECODE("CD");

    private final String suffix;

    @Generated
    public String getSuffix() {
      return this.suffix;
    }

    @Generated
    private FunctionalComponent(final String suffix) {
      this.suffix = suffix;
    }
  }

  public static enum Detail {
    GENERIC_ERROR("000", "GENERIC_ERROR", "Error Generico: %s");

    private String code;
    private String title;
    private String description;

    @Generated
    public String getCode() {
      return this.code;
    }

    @Generated
    public String getTitle() {
      return this.title;
    }

    @Generated
    public String getDescription() {
      return this.description;
    }

    @Generated
    private Detail(final String code, final String title, final String description) {
      this.code = code;
      this.title = title;
      this.description = description;
    }
  }
}
