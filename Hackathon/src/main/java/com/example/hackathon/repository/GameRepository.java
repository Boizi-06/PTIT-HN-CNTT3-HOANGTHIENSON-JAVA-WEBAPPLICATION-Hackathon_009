package com.example.hackathon.repository;

import com.example.hackathon.model.entity.GameDisk;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class GameRepository {
    public List<GameDisk> list = new ArrayList<>();

    public List<GameDisk> findAll() {
        return list;
    }

    public void save(GameDisk game) {
        list.add(game);
    }
    public void delete (int id) {
        list.remove(id);
    }

     public  GameDisk findbyId (int id) {
        return list.get(id);
     }
}
