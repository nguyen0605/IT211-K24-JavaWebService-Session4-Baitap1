package com.re.bt1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    @GetMapping
    public List<Movie> getMovies() {
        return List.of(
                new Movie("M001", "Inception", "Sci-Fi", 8.8),
                new Movie("M002", "Parasite", "Drama", 8.6)
        );
    }

    public record Movie(String movieId, String title, String genre, double rating) {
    }
}
