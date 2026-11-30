package chnu.edu.websecurity26.controllers;

import chnu.edu.websecurity26.models.Game;
import chnu.edu.websecurity26.services.GameService;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/games")
@RequiredArgsConstructor
public class GameController {
    private final GameService gameService;

    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @GetMapping
    public List<Game> getAll() { return gameService.getAllGames(); }

    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @GetMapping("/{id}")
    public Game getGame(@PathVariable String id) {
        return gameService.getGameById(id);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERADMIN')")
    @PostMapping
    public Game createGame(@RequestBody Game game) {
        return gameService.createGame(game);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERADMIN')")
    @PutMapping
    public Game updateGame(@RequestBody Game game) {
        return gameService.updateGame(game);
    }

    @PreAuthorize("hasAuthority('SUPERADMIN')")
    @DeleteMapping("/{id}")
    public void deleteGame(@PathVariable String id) {
        gameService.deleteGame(id);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/hello/admin")
    public String helloAdmin() {
        return "Hello, Administrator.";
    }

    @PreAuthorize("hasAuthority('USER')")
    @GetMapping("/hello/user")
    public String helloUser() {
        return "Hello, user.";
    }

    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @GetMapping("/hello/human")
    public String helloHuman() {
        return "Hello, human.";
    }

    // The annotation below won't work while anyRequest.authorized() is active in SecurityFilterChain.
    @PreAuthorize("permitAll()")
    @GetMapping("/hello")
    public String helloUnknown() {
        return "Hello, wait, do I know you?";
    }
}
