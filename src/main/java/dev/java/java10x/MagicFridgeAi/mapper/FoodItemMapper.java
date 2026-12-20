package dev.java.java10x.MagicFridgeAi.mapper;

import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoRequest;
import dev.java.java10x.MagicFridgeAi.dto.FoodItemDtoResponse;
import dev.java.java10x.MagicFridgeAi.entity.FoodItemEntity;
import org.springframework.stereotype.Component;

@Component
public class FoodItemMapper {

    public FoodItemDtoResponse map (FoodItemEntity foodItemEntity){
        FoodItemDtoResponse response = new FoodItemDtoResponse();
        response.setId(foodItemEntity.getId());
        response.setNome(foodItemEntity.getNome());
        response.setCategoria(foodItemEntity.getCategoria());
        response.setQuantidade(foodItemEntity.getQuantidade());
        response.setValidade(foodItemEntity.getValidade());
        return response;
    }

    public FoodItemEntity map (FoodItemDtoRequest foodItemDtoRequest){
        FoodItemEntity entity = new FoodItemEntity();
        entity.setNome(foodItemDtoRequest.getNome());
        entity.setCategoria(foodItemDtoRequest.getCategoria());
        entity.setQuantidade(foodItemDtoRequest.getQuantidade());
        entity.setValidade(foodItemDtoRequest.getValidade());
        return entity;
    }
}
