package com.example.hackathon.service;

import com.example.hackathon.model.entity.GameDisk;
import com.example.hackathon.repository.GameRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {
@Autowired
    private GameRepository repo;
    public List<GameDisk> getAll (){
        return repo.findAll();
    }
    public void add (GameDisk game ) {
        repo.save(game);
    }
    public void delete (int id) {
        repo.delete(id);
    }
    public GameDisk findbyId (int id) {
        return repo.findbyId(id);
    }


}
