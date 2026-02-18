package pe.com.proyectobase.demo.business.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.com.proyectobase.demo.business.BrandService;
import pe.com.proyectobase.demo.business.mapper.BrandMapper;
import pe.com.proyectobase.demo.model.BrandListResponse;
import pe.com.proyectobase.demo.repository.BrandJpaRepository;
import reactor.core.publisher.Mono;

/**
 * <b>Class</b>: BrandServiceImpl <br/>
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
@Service
@Slf4j
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

  private final BrandJpaRepository brandJpaRepository;


  /**
   * This method decides where to get the data from.
   * First, it must search in the cache storage the vehicle data and retrieves it.
   * In case there is no data in cache storage, it will get by persistence storage.
   * After get data by persistence storage, that data must save in the cache storage.
   *
   * @return a brandControllerResponse object.
   */
  public Mono<BrandListResponse> getBrand() {

    return Mono.fromCallable(brandJpaRepository::findAll)
            .map(BrandMapper::toBrandControllerResponse);
  }


}
