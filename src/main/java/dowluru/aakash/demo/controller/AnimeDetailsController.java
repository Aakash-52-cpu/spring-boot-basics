package dowluru.aakash.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import dowluru.aakash.demo.dto.CreateResponseRequest;
import dowluru.aakash.demo.service.AnimeDetailsService;


@RestController
public class AnimeDetailsController {
    private final AnimeDetailsService animeDetailsService;
    public AnimeDetailsController(AnimeDetailsService animeDetailsService) {
        this.animeDetailsService = animeDetailsService;
    }
    @PostMapping("/details")
    public ResponseEntity<CreateResponseRequest> getAnimeDetails(@RequestParam String name, @RequestParam String animeName) {
        CreateResponseRequest response = animeDetailsService.getAnimeDetails(name, animeName);
        if ("error".equalsIgnoreCase(response.getResult())) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }
}
