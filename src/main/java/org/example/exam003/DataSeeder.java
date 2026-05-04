package org.example.exam003;

import lombok.RequiredArgsConstructor;
import org.example.exam003.entity.*;
import org.example.exam003.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RarityRepository rarityRepo;
    private final GameItemRepository itemRepo;

    public void run(String... args) {

        if(rarityRepo.count()==0){

            Rarity r1=new Rarity(null,"Common",0.6,null);
            Rarity r2=new Rarity(null,"Rare",0.3,null);
            Rarity r3=new Rarity(null,"Legendary",0.1,null);

            rarityRepo.saveAll(List.of(r1, r2, r3));

            for(int i=1;i<=4;i++){
                itemRepo.save(new GameItem(null,"Item "+i,"Game",100.0, LocalDate.now(),null,r1,true));
            }

            for(int i=5;i<=8;i++){
                itemRepo.save(new GameItem(null,"Item "+i,"Game",100.0, LocalDate.now(),null,r2,true));
            }

            for(int i=9;i<=12;i++){
                itemRepo.save(new GameItem(null,"Item "+i,"Game",100.0, LocalDate.now(),null,r3,true));
            }


        }
    }
}