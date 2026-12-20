package dev.java.java10x.MagicFridgeAi.service;

import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoRequest;
import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoResponse;
import dev.java.java10x.MagicFridgeAi.entity.FoodItemEntity;
import dev.java.java10x.MagicFridgeAi.mapper.FoodItemMapper;
import dev.java.java10x.MagicFridgeAi.repository.FoodItemRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;
    private final FoodItemMapper foodItemMapper;

    public FoodItemService(FoodItemRepository foodItemRepository, FoodItemMapper foodItemMapper) {
        this.foodItemRepository = foodItemRepository;
        this.foodItemMapper = foodItemMapper;
    }

    public FoodItemDtoResponse criar(FoodItemDtoRequest foodItemDtoRequest){
        FoodItemEntity foodItemEntity = foodItemMapper.map(foodItemDtoRequest);
        foodItemEntity = foodItemRepository.save(foodItemEntity);
        return foodItemMapper.map(foodItemEntity);
    }

    public List<FoodItemDtoResponse> listar(){
        List<FoodItemEntity> foodItemEntity = foodItemRepository.findAll();
        return foodItemEntity.stream()
                .map(foodItemMapper::map)
                .toList();
    }

    public FoodItemDtoResponse buscarPorId(Long id){
        FoodItemEntity foodItemEntity = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comida não encontrada!"));
        return foodItemMapper.map(foodItemEntity);
    }

    public FoodItemDtoResponse alterar(Long id, FoodItemDtoRequest foodItemDtoRequest){
       foodItemRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comida não encontrada!"));
        FoodItemEntity newFood = foodItemMapper.map(foodItemDtoRequest);
        newFood.setId(id);
        FoodItemEntity foodSave = foodItemRepository.save(newFood);
        return foodItemMapper.map(foodSave);
    }

    public FoodItemDtoResponse deletar(Long id){
        FoodItemEntity food = foodItemRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comida não encontarada!"));
        foodItemRepository.deleteById(id);
        return foodItemMapper.map(food);
    }
}
