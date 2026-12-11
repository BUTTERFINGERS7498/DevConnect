package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;

import java.time.LocalDateTime;
import java.util.List;

public class DeveloperResponse {

    private Long developerId;
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private List<String> skills;
    private String linkedInURL;
    private String gitHubURL;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static DeveloperResponse from(Developer developer) {
        DeveloperResponse response = new DeveloperResponse();
        response.developerId = developer.getDeveloperId();
        response.name = developer.getName();
        response.email = developer.getEmail();
        response.phoneNumber = developer.getPhoneNumber();
        response.bio = developer.getBio();
        response.skills = developer.getSkills() == null ? List.of() : List.copyOf(developer.getSkills());
        response.linkedInURL = developer.getLinkedInURL();
        response.gitHubURL = developer.getGitHubURL();
        response.createdAt = developer.getCreatedAt();
        response.updatedAt = developer.getUpdatedAt();
        return response;
    }

    public Long getDeveloperId() { return developerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getBio() { return bio; }
    public List<String> getSkills() { return skills; }
    public String getLinkedInURL() { return linkedInURL; }
    public String getGitHubURL() { return gitHubURL; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
