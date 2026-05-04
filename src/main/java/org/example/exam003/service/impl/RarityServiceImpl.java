package org.example.exam003.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.exam003.entity.Rarity;
import org.example.exam003.repository.RarityRepository;
import org.example.exam003.service.IRarityService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RarityServiceImpl implements IRarityService {

    private final RarityRepository repo;

    public List<Rarity> findAll() {
        return repo.findAll();
    }
}