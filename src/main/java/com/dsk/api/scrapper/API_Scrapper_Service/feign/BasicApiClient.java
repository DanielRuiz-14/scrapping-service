package com.dsk.api.scrapper.API_Scrapper_Service.feign;

import com.dsk.api.scrapper.API_Scrapper_Service.feign.dto.LigaAfadeCategoriaDTO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "basicApiClient",
    url = "${api.liga_afade.base_url}"
)
public interface BasicApiClient {

  @GetMapping("/categorias/fase/{faseId}")
  List<LigaAfadeCategoriaDTO> getCategoriasByFase(@PathVariable("faseId") Integer faseId);

}
