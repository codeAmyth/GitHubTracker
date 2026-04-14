package com.githubTracker.GitHubTracker;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GitService {

    private final RestClient restClient = RestClient.create();

    public List<GithubActivity> getUserInfo(String username) {
        List<Map<String, Object>> response =  restClient.get()
               .uri("https://api.github.com/users/{username}/events", username)
               .retrieve()
               .body(List.class);

       List<GithubActivity> result = new ArrayList<>();

       if (response == null) return result;

       for (Map<String, Object> event : response) {
           String type = (String) event.get("type");

           Map<String, Object> repoMap = (Map<String, Object>) event.get("repo");
           String repoName = repoMap != null ? (String) repoMap.get("name") : "unknown";

           String message = generateMessage(type , repoName);

           GithubActivity activity = new GithubActivity(type, repoName, message);
           result.add(activity);
       }
       return result;
    }

    private String generateMessage(String type, String repoName) {
        return switch (type) {
            case "PushEvent" -> "Pushed commites to " + repoName;
            case "IssuesEvent" -> "Opened an issue in " + repoName;
            case "WatchEvent" -> "Starred " + repoName;
            case "ForkEvent" -> "Forked " + repoName;
            case "CreateEvent" -> "Created something in " + repoName;
            default -> "Performed " + type + " on " + repoName;
        };
    }
}
