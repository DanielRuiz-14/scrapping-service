package com.dsk.api.scrapper.API_Scrapper_Service.testing;

import com.dsk.api.scrapper.API_Scrapper_Service.feign.BasicApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("testing")
@RequiredArgsConstructor
public class TestingResource {

  private final BasicApiClient basicApiClient;


  @GetMapping("1")
  public void test1() {
    basicApiClient.getCategoriasByFase(8);
  }
}