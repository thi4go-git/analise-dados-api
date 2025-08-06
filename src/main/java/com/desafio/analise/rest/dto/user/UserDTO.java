package com.desafio.analise.rest.dto.user;

import lombok.Getter;
import lombok.Setter;
import java.util.List;
import java.util.UUID;


@Getter
@Setter
public class UserDTO {
    private UUID id;
    private String name;
    private int age;
    private int score;
    private boolean active;
    private String country;
    private UserTeamDTO team;
    private List<UserLog> logs;
}
