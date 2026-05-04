package org.example.exam003.repository;

import org.example.exam003.entity.Rarity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RarityRepository extends JpaRepository<Rarity, Long> {
}