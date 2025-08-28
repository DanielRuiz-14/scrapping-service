package com.dsk.api.scrapper.API_Scrapper_Service.feign.dto;


public record LigaAfadeCategoriaDTO(
    Integer id,
    String descripcion,
    // TODO revisar el tipo de imagen
    String imagen,
    Integer orden
) {

}
