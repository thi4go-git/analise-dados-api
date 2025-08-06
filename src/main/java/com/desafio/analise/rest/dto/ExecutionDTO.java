package com.desafio.analise.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;


@Getter
@Setter
public class ExecutionDTO {
    private LocalDateTime timestamp;

    @JsonProperty("execution_time_ms")
    private long executionTimeMs;

    public ExecutionDTO (){
        this.timestamp = LocalDateTime.now();
    }
}
