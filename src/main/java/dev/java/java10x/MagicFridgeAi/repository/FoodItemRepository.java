package dev.java.java10x.MagicFridgeAi.repository;

import dev.java.java10x.MagicFridgeAi.entity.FoodItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodItemRepository extends JpaRepository<FoodItemEntity, Long> {
}
