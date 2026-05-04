package org.example.exam003.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.exam003.entity.GameItem;
import org.example.exam003.repository.GameItemRepository;
import org.example.exam003.service.IGameItemService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GameItemServiceImpl implements IGameItemService {

    private final GameItemRepository repo;

    public Page<GameItem> getAll(int page) {
        return repo.findAll(PageRequest.of(page,5));
    }

    public void save(GameItem item) {
        repo.save(item);
    }

    public GameItem findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}