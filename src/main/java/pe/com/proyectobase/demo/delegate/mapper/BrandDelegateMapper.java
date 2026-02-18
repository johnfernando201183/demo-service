package pe.com.proyectobase.demo.delegate.mapper;

import lombok.experimental.UtilityClass;
import pe.com.proyectobase.demo.expose.schema.DatosMarca;
import pe.com.proyectobase.demo.expose.schema.MarcaRecurso;
import pe.com.proyectobase.demo.model.BrandListResponse;
import pe.com.proyectobase.demo.model.BrandResponse;

import java.util.ArrayList;
import java.util.List;

/**
 * <b>Class</b>: BrandDelegateMapper <br/>
 * <b>Copyright</b>: 2026 Pacifico Seguros - Soaint <br/>.
 *
 * @author 2026  Pacifico Seguros - Soaint <br/>
 * <u>Service Provider</u>: Soaint <br/>
 * <u>Developed by</u>: John Salazar <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     17/02/2026 Creación de Clase.
 *   </li>
 * </ul>
 */
@UtilityClass
public class BrandDelegateMapper {

  /**
   * Mapea BrandListResponse a DatosMarca.
   * @param brandListResponse Respuesta del servicio con la lista de marcas.
   * @return DatosMarca con la información mapeada.
   */
  public static DatosMarca toDatosMarca(BrandListResponse brandListResponse) {
    if (brandListResponse == null || brandListResponse.getBrandResponse() == null) {
      return new DatosMarca();
    }

    List<MarcaRecurso> marcaRecursos = new ArrayList<>();

    for (BrandResponse brand : brandListResponse.getBrandResponse()) {
      MarcaRecurso marcaRecurso = new MarcaRecurso();
      marcaRecurso.setCodMarca(brand.getCodMarca());
      marcaRecurso.setDesMarca(brand.getDesMarca());
      marcaRecurso.setCodMarcaApeSeg(brand.getCodMarcaApeSeg());
      marcaRecursos.add(marcaRecurso);
    }

    DatosMarca datosMarca = new DatosMarca();
    datosMarca.setDatos(marcaRecursos);

    return datosMarca;
  }
}

