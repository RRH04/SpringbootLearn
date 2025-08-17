package org.example.service;

import org.example.entity.Player;

import java.util.List;

public interface PlayerService {
   public List<Player> getplayerList();

   Player getPlayerByName(String name);
}
