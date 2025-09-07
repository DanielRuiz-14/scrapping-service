package com.dsk.api.scrapper.API_Scrapper_Service.afade.feign;

import com.dsk.api.scrapper.API_Scrapper_Service.afade.dto.AfadeCategoryDTO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "basicApiClient",
    url = "${api.liga_afade.base_url}"
)
public interface AfadeApiClient {

  @GetMapping("/categorias/fase/{faseId}")
  List<AfadeCategoryDTO> getCategoriesByFase(@PathVariable("faseId") Integer faseId);

}
