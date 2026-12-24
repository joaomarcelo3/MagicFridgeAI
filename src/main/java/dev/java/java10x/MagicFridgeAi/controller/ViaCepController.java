package dev.java.java10x.MagicFridgeAi.controller;

import dev.java.java10x.MagicFridgeAi.dto.ViaCepDto;
import dev.java.java10x.MagicFridgeAi.service.ViaCepService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/cep")
public class ViaCepController {

    private final ViaCepService viaCepService;

    public ViaCepController(ViaCepService viaCepService) {
        this.viaCepService = viaCepService;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<ViaCepDto> consultarPorCep(@PathVariable String cep) {
         ViaCepDto cepResponse = viaCepService.consultarPorCep(cep);
         return ResponseEntity.ok().body(cepResponse);
    }
}
