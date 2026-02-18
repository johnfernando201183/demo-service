package pe.com.proyectobase.demo.delegate.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;
import pe.com.proyectobase.demo.business.BrandService;
import pe.com.proyectobase.demo.delegate.mapper.BrandDelegateMapper;
import pe.com.proyectobase.demo.expose.controller.MarcasApiDelegate;
import pe.com.proyectobase.demo.expose.schema.DatosMarca;
import reactor.core.publisher.Mono;

/**
 * <b>Class</b>: BrandDelegateImpl <br/>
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
@RequiredArgsConstructor
@Service
public class BrandDelegateImpl implements MarcasApiDelegate {

  private final BrandService brandService;

  @Override
  public Mono<DatosMarca> obtenerMarcas(String transaccionId, String aplicacionId, String nombreAplicacion, String usuarioConsumidorId, String nombreServicioConsumidor, String ocpApimSubscriptionKey, String tokenSeguridad, ServerWebExchange exchange) {
    return brandService.getBrand()
        .map(BrandDelegateMapper::toDatosMarca);
  }
}
