package com.desafio.analise.rest.dto.topcountrie;

import com.desafio.analise.rest.dto.ExecutionDTO;
import lombok.Getter;
import lombok.Setter;
import java.util.List;


public class TopCoutrieResponseDTO extends ExecutionDTO {
    @Getter
    @Setter
    private List<CountrieDTO> countries;
}
