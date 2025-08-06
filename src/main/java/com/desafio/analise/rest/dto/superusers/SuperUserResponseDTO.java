package com.desafio.analise.rest.dto.superusers;

import com.desafio.analise.rest.dto.ExecutionDTO;
import com.desafio.analise.rest.dto.user.UserDTO;
import lombok.Getter;
import lombok.Setter;
import java.util.List;


public class SuperUserResponseDTO  extends ExecutionDTO {
    @Getter
    @Setter
    private List<UserDTO> data;
}
