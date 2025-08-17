package org.example.controller;


import org.example.entity.Player;
import org.example.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class PlayerController {

    @Autowired
    private PlayerService playerservice;
    @RequestMapping("/api/PlayerList")
    public List<Player> GetPlayerList()
    {
        return playerservice.getplayerList();
    }
    @RequestMapping("/api/PlayerByName")
    public Player PlayerByName(@RequestParam String name)
    {
        return playerservice.getPlayerByName(name);
    }
}
