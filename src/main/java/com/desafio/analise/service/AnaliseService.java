package com.desafio.analise.service;

import com.desafio.analise.rest.dto.superusers.SuperUserResponseDTO;
import com.desafio.analise.rest.dto.topcountrie.CountrieDTO;
import com.desafio.analise.rest.dto.topcountrie.TopCoutrieResponseDTO;
import com.desafio.analise.rest.dto.user.UserResponseDTO;
import com.desafio.analise.rest.dto.user.UserDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class AnaliseService {

    private List<UserDTO> usuariosCache = new ArrayList<>();

    public UserResponseDTO saveUsers(MultipartFile usuarios) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            usuariosCache = objectMapper.readValue(
                    usuarios.getInputStream(),
                    new TypeReference<>() {}
            );
            UserResponseDTO userResponse = new UserResponseDTO();
            userResponse.setUserCount(usuariosCache.size());
            return userResponse;
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler JSON do arquivo", e);
        }
    }

    public SuperUserResponseDTO superusers(){
        Instant inicio = Instant.now();
        List<UserDTO> data = usuariosCache.stream()
                .filter(user -> user.isActive() && user.getScore() >= 900)
                .toList();
        Duration duracao = Duration.between(inicio, Instant.now());
        SuperUserResponseDTO superUserResponseDTO = new SuperUserResponseDTO();
        superUserResponseDTO.setExecutionTimeMs(duracao.toMillis());
        superUserResponseDTO.setData(data);

        return superUserResponseDTO;
    }

    public TopCoutrieResponseDTO topCountries(){
        Instant inicio = Instant.now();

        List<CountrieDTO> countries = usuariosCache.stream()
                .collect(Collectors.groupingBy(UserDTO::getCountry, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                .limit(5)
                .map(entry -> new CountrieDTO(entry.getKey(), entry.getValue().intValue()))
                .toList();

        Duration duracao = Duration.between(inicio, Instant.now());
        TopCoutrieResponseDTO topCoutrieResponseDTO = new TopCoutrieResponseDTO();
        topCoutrieResponseDTO.setExecutionTimeMs(duracao.toMillis());
        topCoutrieResponseDTO.setCountries(countries);

        return topCoutrieResponseDTO;
    }




}
