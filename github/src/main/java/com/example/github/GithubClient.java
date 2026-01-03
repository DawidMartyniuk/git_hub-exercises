package com.example.github;

import org.springframework.web.client.RestClient;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
class GithubClient{
    private final  RestClient restClient;

    GithubClient() {
        this.restClient = RestClient.builder()
            .baseUrl("https://api.github.com")
            .build();
    }

   List<Map<String, Object>> getRepositories(String username) {
        return restClient.get()
                .uri("/users/{username}/repos", username)
                .retrieve()
                .body(List.class);
    }

    List<Map<String, Object>> getBranches(String owner, String repo) {
        return restClient.get()
                .uri("/repos/{owner}/{repo}/branches", owner, repo)
                .retrieve()
                .body(List.class);
    }


}