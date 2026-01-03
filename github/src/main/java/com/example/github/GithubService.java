package com.example.github;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GithubService {
    private final GithubClient githubClient;

    public GithubService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }
    public List<Map<String,Object>> getUserRepositories(String username) {

        List<Map<String, Object>> repos = githubClient.getRepositories(username);
        List<Map<String, Object>> result = new ArrayList<>();
        for(Map<String, Object> repo: repos){
            Boolean isFork = (Boolean) repo.get("fork");
            if(Boolean.TRUE.equals(isFork)) {
                continue;
            }

            String repoName = (String) repo.get("name");
            Map<String, Object> owner = (Map<String, Object>) repo.get("owner");
            String ownerLogin = (String) owner.get("login");

            List<Map<String, Object>> branches =
                    githubClient.getBranches(ownerLogin, repoName);
            List<Map<String, Object>> branchesResult = new ArrayList<>();
            for (Map<String, Object> branche : branches) {
                String branchName = (String) branche.get("name");
                Map<String, Object> commit = (Map<String, Object>) branche.get("commit");
                String sha = (String) commit.get("sha");
                

                branchesResult.add(Map.of(
                        "name", branchName,
                        "lastCommitSha", sha
                ));
            }
         result.add(Map.of(
                "repositoryName", repoName,
                "ownerLogin", ownerLogin,
                "branches", branchesResult
        ));
    }
        return result;
}
    
}