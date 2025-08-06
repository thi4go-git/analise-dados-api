package com.desafio.analise.rest.dto.topcountrie;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CountrieDTO {
    private String country;
    private int total;
}
