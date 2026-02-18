package pe.com.proyectobase.demo.business.mapper;

import lombok.experimental.UtilityClass;
import pe.com.proyectobase.demo.model.BrandListResponse;
import pe.com.proyectobase.demo.model.BrandResponse;
import pe.com.proyectobase.demo.repository.model.BrandData;

import java.util.List;

/**
 * <b>Class</b>: BrandMapper <br/>
 * <b>Copyright</b>: 2023 Pacifico Seguros - La Chakra <br/>.
 *
 * @author 2023  Pacifico Seguros - La Chakra <br/>
 * <u>Service Provider</u>: Soaint Peru SAC <br/>
 * <u>Developed by</u>: Carlos Valenzuela <br/>
 * <u>Changes:</u><br/>
 * <ul>
 *   <li>
 *     August 18, 2023 Creación de Clase.
 *   </li>
 * </ul>
 */
@UtilityClass
public class BrandMapper {

  /**
   * This method is used to get a brandControllerResponse.
   * @param brandResult A list of brandResponse objects which contains brands information.
   * @return one brandControllerResponse.
   * */
  public static BrandListResponse toBrandControllerResponse(List<BrandData> brandResult) {

    final List<BrandResponse> brandResponseList = brandResult.stream()
        .map(brandData -> BrandResponse.builder()
            .codMarca(brandData.getCodMarca())
            .desMarca(brandData.getDesMarca())
            .codMarcaApeSeg(brandData.getCodMarcaApeSeg()).build())
        .toList();

    return BrandListResponse.builder()
        .brandResponse(brandResponseList)
        .build();
  }

}
