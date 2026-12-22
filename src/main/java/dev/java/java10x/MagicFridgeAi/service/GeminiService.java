package dev.java.java10x.MagicFridgeAi.service;

import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoRequest;
import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class GeminiService {

    private final WebClient webClient;
    private final String apiKey;

    public GeminiService(WebClient webClient, @Value("${gemini.api.key}") String apiKey) {
        this.webClient = webClient;
        this.apiKey = apiKey;
    }

    public Mono<String> generatRecipe(List<FoodItemDtoResponse> foodItemDtoResponses){

        String alimentos = foodItemDtoResponses.stream()
                .map(food -> String.format("%s (%s) - Quantidade: %d, Validade: %s",
                        food.getNome(), food.getCategoria(), food.getQuantidade(), food.getValidade()))
                .collect(Collectors.joining("\n"));

        String prompt = "Sugira uma receita usando os alimentos da minha geladeira listados abaixo. "
                + "Priorize os que vencem primeiro e responda em português.\n\n"
                + "Alimentos:\n" + alimentos;

        Map<String, Object> corpo = Map.of(
        "model", "gemini-3.5-flash-lite",
        "input", prompt
        );

        return webClient.post()
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(corpo)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    var steps = (List<Map<String, Object>>) response.get("steps");
                    if (steps != null) {
                        for (Map<String, Object> step : steps) {
                            if ("model_output".equals(step.get("type"))) {
                                var content = (List<Map<String, Object>>) step.get("content");
                                if (content != null && !content.isEmpty()) {
                                    return content.getFirst().get("text").toString();
                                }
                            }
                        }
                    }
                    return "Nenhuma receita foi gerada.";
                });
    }

}
