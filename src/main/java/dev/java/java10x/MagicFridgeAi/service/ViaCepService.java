package dev.java.java10x.MagicFridgeAi.service;

import dev.java.java10x.MagicFridgeAi.dto.ViaCepDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ViaCepService {

    private final WebClient webClient;

    public ViaCepService(WebClient webClient) {
        this.webClient = webClient;
    }

    public ViaCepDto consultarPorCep(String cep) {

        if (cep == null  || !cep.matches("\\d{8}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cep inválido");
        }

        try {
            ViaCepDto cepValido =  webClient.get()
                    .uri("https://viacep.com.br/ws/" + cep + "/json")
                    .retrieve()
                    .bodyToMono(ViaCepDto.class)
                    .block();

            if (cepValido == null ||Boolean.TRUE.equals(cepValido.getErro())) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cep não encontrado");
            }
            return cepValido;

        }catch (WebClientRequestException e) {
           System.err.println("Erro de conexão ou timeout: " + e.getMessage());
           throw new ResponseStatusException(HttpStatus.BAD_GATEWAY);
        }catch (WebClientResponseException e) {
            throw  new ResponseStatusException(HttpStatus.BAD_GATEWAY);
        }
    }

}
