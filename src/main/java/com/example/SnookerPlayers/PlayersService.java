package com.example.SnookerPlayers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PlayersService {

    @Autowired
    PlayersRepository playersRepository;

    public boolean addNewPlayer(Players players){
        Optional<Players> foundPlayer = playersRepository.findById(players.getId());
        if (foundPlayer.isPresent()){
            return false;
        }else {
            playersRepository.save(players);
            return true;
        }
    }

    public Optional<Players> getPlayerById(int id){
        Optional<Players> foundPerson = playersRepository.findById(id);

        if (foundPerson.isPresent()) {
            return foundPerson;
        } else {
            return Optional.empty();
        }
    }

    public List<Players> getAllPlayers(){
        return playersRepository.findAll();
    }

    public boolean deletePlayerById(int id) {
        if (!playersRepository.existsById(id)) {
            return false;
        }

        playersRepository.deleteById(id);
        return true;
    }
}



