package com.desafio.analise.rest.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    private String message = "Arquivo recebido com sucesso";

    @JsonProperty("user_count")
    private Integer userCount;
}
