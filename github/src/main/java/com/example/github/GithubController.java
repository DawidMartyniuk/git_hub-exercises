package com.example.github;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientResponseException;


import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/users")
public class GithubController {
     private final GithubService githubService;

    GithubController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/{username}/repositories")
    List<Map<String, Object>> getUserRepositories(@PathVariable  String username){
        try{
            return githubService.getUserRepositories(username);
        }catch (RestClientResponseException ex){
            if (ex.getStatusCode().value() == 404) {
                throw new UserNotFoundException();
            }
            throw ex;
        }
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    Map<String, Object> handleUserNotFound() {
        return Map.of(
            "status", 404,
            "message", "User not found"
        );
    }
        static class UserNotFoundException extends RuntimeException {}
}