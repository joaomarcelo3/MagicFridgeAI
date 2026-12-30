package dev.java.java10x.MagicFridgeAi.controller;

import dev.java.java10x.MagicFridgeAi.dto.ViaCepDto;
import dev.java.java10x.MagicFridgeAi.service.ViaCepService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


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

    @GetMapping("/{uf}/{cidade}/{logradouro}")
    public ResponseEntity<List<ViaCepDto>> buscarEnderecos(@PathVariable String uf, @PathVariable String cidade, @PathVariable String logradouro){
        List<ViaCepDto> listCepResponse = viaCepService.buscarEnderecos(uf, cidade, logradouro);
        return ResponseEntity.ok().body(listCepResponse);
    }
}
