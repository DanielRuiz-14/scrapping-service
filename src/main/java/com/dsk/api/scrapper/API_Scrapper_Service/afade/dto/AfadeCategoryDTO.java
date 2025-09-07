package com.dsk.api.scrapper.API_Scrapper_Service.afade.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

public record AfadeCategoryDTO(

    Integer id,

    @JsonProperty("descripcion")
    String description,
    // TODO revisar el tipo de imagen
    @JsonProperty("imagen")
    String image,
    @JsonProperty("orden")
    Integer order
) {

}
