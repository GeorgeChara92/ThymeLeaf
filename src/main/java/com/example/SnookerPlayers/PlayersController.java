package com.example.SnookerPlayers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@RestController
@Controller
public class PlayersController {

    @Autowired
    private PlayersRepository playersRepository;

    @Autowired
    private PlayersService playersService;

    @PostMapping("/snooker/add_new_player")
    private String addNewPlayer (@RequestBody Players players){
        Boolean wasAdded = playersService.addNewPlayer(players);
        if(wasAdded){
            return "Player added successfully";
        }else {
            return "Player was not added - user with ID " + players.getId() + " already exists";
        }
    }

    @GetMapping("/snooker/get_all_users")
    public List<Players> getAllPlayers() {
        List<Players> allPeople = playersService.getAllPlayers();
        return allPeople;
    }



    @GetMapping("/snooker/get_user_by_id/{id}")
    public String getUserById(@PathVariable int id) {
        Optional<Players> p = playersService.getPlayerById(id);
        if (p.isEmpty()){
            return "Player not found";
        }else{
            return p.toString();
        }

    }

    @DeleteMapping("/snooker/delete_user_by_id/{id}")
    public String deletePlayer(@PathVariable int id) {

        boolean deleted = playersService.deletePlayerById(id);

        if (deleted) {
            return "Player with id " + id + " successfully removed";
        } else {
            return "Player with id " + id + " not found";
        }
    }




}
