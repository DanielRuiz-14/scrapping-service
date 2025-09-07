package com.dsk.api.scrapper.API_Scrapper_Service.afade;

import com.dsk.api.scrapper.API_Scrapper_Service.afade.dto.AfadeCategoryDTO;
import com.dsk.api.scrapper.API_Scrapper_Service.afade.feign.AfadeApiClient;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {

  private final AfadeApiClient afadeApiClient;

  public List<AfadeCategoryDTO> getCategoriesByFase(int fase) {
    return afadeApiClient.getCategoriesByFase(fase);
  }
}
