package com.desafio.analise.rest.dto.user;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class UserTeamDTO {
    private String name;
    private boolean leader;
    private List<UserProjectDTO> projects;
}
