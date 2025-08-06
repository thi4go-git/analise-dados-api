package com.desafio.analise.rest.controller;

import com.desafio.analise.rest.dto.superusers.SuperUserResponseDTO;
import com.desafio.analise.rest.dto.topcountrie.TopCoutrieResponseDTO;
import com.desafio.analise.rest.dto.user.UserResponseDTO;
import com.desafio.analise.service.AnaliseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;



@RestController
@RequiredArgsConstructor
public class AnaliseController {

    private final AnaliseService analiseService;

    @PostMapping("/users")
    public ResponseEntity<UserResponseDTO> saveUsers(@RequestParam("usuarios") MultipartFile usuarios) {
        UserResponseDTO userResponseDTO = analiseService.saveUsers(usuarios);
        return ResponseEntity.ok().body(userResponseDTO);
    }

    @GetMapping("/superusers")
    public ResponseEntity<SuperUserResponseDTO> superusers() {
        SuperUserResponseDTO superUserResponseDTO = analiseService.superusers();
        return ResponseEntity.ok().body(superUserResponseDTO);
    }

    @GetMapping("/top-countries")
    public ResponseEntity<TopCoutrieResponseDTO> topCountries() {
        TopCoutrieResponseDTO topCoutrieResponseDTO = analiseService.topCountries();
        return ResponseEntity.ok().body(topCoutrieResponseDTO);
    }

}
