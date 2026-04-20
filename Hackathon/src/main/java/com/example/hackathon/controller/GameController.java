package com.example.hackathon.controller;


import com.example.hackathon.model.entity.GameDisk;
import com.example.hackathon.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("games")
public class GameController {
    @Autowired
    private GameService service;

    @GetMapping
    public String list (Model model) {
        model.addAttribute("games", service.getAll());
        return "list";
    }
    @GetMapping("/add")
    public String showForm (Model model) {
        model.addAttribute("game",new GameDisk());
        return "form";
    }
     @PostMapping("/save")
    public String save (@ModelAttribute GameDisk game) {
        service.add(game);
        return "redirect:/games";
     }

    @GetMapping("/delete/{id}")
    public String delete (@PathVariable int id) {
        service.delete(id);
        return "redirect:/games";
    }

}
