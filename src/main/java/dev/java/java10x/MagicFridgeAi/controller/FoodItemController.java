package dev.java.java10x.MagicFridgeAi.controller;

import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoRequest;
import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoResponse;
import dev.java.java10x.MagicFridgeAi.service.FoodItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @PostMapping()
    public ResponseEntity<FoodItemDtoResponse> criar(@RequestBody FoodItemDtoRequest foodItemDtoRequest){
        FoodItemDtoResponse foodItemDtoResponse = foodItemService.criar(foodItemDtoRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(foodItemDtoResponse);
    }

    @GetMapping()
    public List<FoodItemDtoResponse> listar(){
        List<FoodItemDtoResponse> foodItemDtoResponse = foodItemService.listar();
        return foodItemDtoResponse;
    }

    @GetMapping("/{id}")
    public FoodItemDtoResponse buscarPorId(@PathVariable Long id){
        FoodItemDtoResponse foodItemDtoResponse = foodItemService.buscarPorId(id);
        return foodItemDtoResponse;
    }

    @PutMapping("/{id}")
    public FoodItemDtoResponse alterar(@PathVariable Long id, @RequestBody FoodItemDtoRequest foodItemDtoRequest){
        FoodItemDtoResponse foodItemDtoResponse = foodItemService.alterar(id, foodItemDtoRequest);
        return foodItemDtoResponse;
    }

    @DeleteMapping("/{id}")
    public FoodItemDtoResponse deletar(@PathVariable Long id){
        FoodItemDtoResponse foodItemDtoResponse = foodItemService.deletar(id);
        return foodItemDtoResponse;
    }
}
