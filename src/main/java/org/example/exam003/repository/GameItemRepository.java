package org.example.exam003.repository;

import org.example.exam003.entity.GameItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameItemRepository extends JpaRepository<GameItem, Long> {
}