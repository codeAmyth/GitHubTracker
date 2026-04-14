package com.githubTracker.GitHubTracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Controller {

    @Autowired
    private GitService gitService;

    @GetMapping("/users/{username}/activity")
    public List<GithubActivity> getGitInfo(@PathVariable String username) {
        return gitService.getUserInfo(username);
    }
}
