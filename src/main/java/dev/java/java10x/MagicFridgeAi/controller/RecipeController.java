package dev.java.java10x.MagicFridgeAi.controller;

import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoResponse;
import dev.java.java10x.MagicFridgeAi.service.FoodItemService;
import dev.java.java10x.MagicFridgeAi.service.GeminiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/gemini")
public class RecipeController {

    private final GeminiService geminiService;
    private final FoodItemService foodItemService;

    public RecipeController(GeminiService geminiService, FoodItemService foodItemService) {
        this.geminiService = geminiService;
        this.foodItemService = foodItemService;
    }

    @GetMapping("/recipe-test")
    public Mono<ResponseEntity<String>> generatRecipe(){
        List<FoodItemDtoResponse> comidas = foodItemService.listar();
         return geminiService.generatRecipe(comidas)
                 .map(ResponseEntity::ok)
                 .defaultIfEmpty(ResponseEntity.noContent().build());
    }
}
