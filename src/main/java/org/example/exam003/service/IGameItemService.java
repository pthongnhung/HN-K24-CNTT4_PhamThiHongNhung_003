package org.example.exam003.service;

import org.example.exam003.entity.GameItem;
import org.springframework.data.domain.Page;

public interface IGameItemService {
    Page<GameItem> getAll(int page);
    void save(GameItem item);
    GameItem findById(Long id);
    void delete(Long id);
}