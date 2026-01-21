package com.example.SnookerPlayers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CoreController {

    private final PlayersService playersService;

    public CoreController(PlayersService playersService) {
        this.playersService = playersService;
    }

    @GetMapping("/home")
    public String goHome() {
        return "home";
    }

    @GetMapping("/all_players")
    public String showAllPlayers(Model model) {
        model.addAttribute("players", playersService.getAllPlayers());
        return "players";
    }
}
