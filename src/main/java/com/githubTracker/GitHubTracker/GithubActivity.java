package com.githubTracker.GitHubTracker;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GithubActivity {

    private String eventType;
    private String repo;
    private String message;
}
