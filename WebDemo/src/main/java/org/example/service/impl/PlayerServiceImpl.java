package org.example.service.impl;


import org.example.entity.Player;
import org.example.mapper.PlayerMapper;
import org.example.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerServiceImpl implements PlayerService {
    @Autowired
    private PlayerMapper playerMapper;
    @Override
    public Player getPlayerByName(String name) {
        return playerMapper.GetPlayerByName( name);
    }


    @Override
    public List<Player> getplayerList() {

        return playerMapper.GetPlayerList();
    }
}
