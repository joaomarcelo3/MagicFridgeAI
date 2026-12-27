package dev.java.java10x.MagicFridgeAi.service;

import dev.java.java10x.MagicFridgeAi.dto.ViaCepDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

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

        ViaCepDto cepValido =  webClient.get()
                .uri("https://viacep.com.br/ws/" + cep + "/json")
                .retrieve()
                .onStatus(status -> status.isError(), resposta -> Mono.error(new ResponseStatusException(HttpStatus.BAD_GATEWAY)))
                .bodyToMono(ViaCepDto.class)
                .timeout(Duration.ofSeconds(5))
                .onErrorMap(TimeoutException.class,
                        e -> new ResponseStatusException(HttpStatus.GATEWAY_TIMEOUT))
                .onErrorMap(WebClientRequestException.class,
                        erro -> new ResponseStatusException(HttpStatus.BAD_GATEWAY))
                .block();

        if (cepValido == null ||Boolean.TRUE.equals(cepValido.getErro())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cep não encontrado");
        }
        return cepValido;
    }
}
