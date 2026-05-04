package org.example.exam003.converter;

import lombok.RequiredArgsConstructor;
import org.example.exam003.entity.Rarity;
import org.example.exam003.repository.RarityRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StringToRarityConverter implements Converter<String, Rarity> {

    private final RarityRepository rarityRepository;

    @Override
    public Rarity convert(String source) {
        if (source == null || source.isEmpty()) return null;
        return rarityRepository.findById(Long.parseLong(source)).orElse(null);
    }
}