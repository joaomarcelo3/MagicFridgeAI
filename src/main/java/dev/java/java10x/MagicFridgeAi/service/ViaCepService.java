package dev.java.java10x.MagicFridgeAi.service;

import dev.java.java10x.MagicFridgeAi.dto.ViaCepDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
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
                .uri("https://viacep.com.br/ws/{cep}/json", cep)
                .retrieve()
                .onStatus(HttpStatusCode::isError, resposta -> Mono.error(new ResponseStatusException(HttpStatus.BAD_GATEWAY)))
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

    public List<ViaCepDto> buscarEnderecos(String uf, String cidade, String logradouro){

        if (uf == null || uf.length() != 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "UF inválida");
        }

        if (cidade == null  || cidade.length() < 3 || cidade.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cidade inválida");
        }

        if (logradouro == null  || logradouro.length() < 3 || logradouro.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Logradouro inválido");
        }

        List<ViaCepDto> enderecos =  webClient.get()
                .uri("https://viacep.com.br/ws/{uf}/{cidade}/{logradouro}/json", uf, cidade, logradouro)
                .retrieve()
                .onStatus(HttpStatusCode::isError, resposta -> Mono.error(new ResponseStatusException(HttpStatus.BAD_GATEWAY)))
                .bodyToFlux(ViaCepDto.class)
                .collectList()
                .timeout(Duration.ofSeconds(5))
                .onErrorMap(TimeoutException.class,
                        e -> new ResponseStatusException(HttpStatus.GATEWAY_TIMEOUT))
                .onErrorMap(WebClientRequestException.class,
                        erro -> new ResponseStatusException(HttpStatus.BAD_GATEWAY))
                .block();

        if (enderecos.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum endereço encontrado");
        }
        return enderecos;
    }
}
