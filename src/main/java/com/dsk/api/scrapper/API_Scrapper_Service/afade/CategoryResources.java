package com.dsk.api.scrapper.API_Scrapper_Service.afade;

import com.dsk.api.scrapper.API_Scrapper_Service.afade.dto.AfadeCategoryDTO;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController("category")
@RequiredArgsConstructor
public class CategoryResources {

  private final CategoryService categoriesService;

  @GetMapping("/{fase}")
  public List<AfadeCategoryDTO> getCategoriesByFase(@PathVariable int fase) {
    return categoriesService.getCategoriesByFase(fase);
  }
}
