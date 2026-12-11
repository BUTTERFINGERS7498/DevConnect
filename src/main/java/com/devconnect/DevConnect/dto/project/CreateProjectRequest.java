package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class CreateProjectRequest {

    @NotBlank
    @Size(max = 200)
    private String projectTitle;

    @NotBlank
    @Size(max = 2000)
    private String description;

    private List<String> skills = new ArrayList<>();

    @NotNull
    @Positive
    private Long ownerId;

    @Size(max = 255)
    private String githubUrl;

    private List<Long> members = new ArrayList<>();

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public String getGithubUrl() { return githubUrl; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
    public List<Long> getMembers() { return members; }
    public void setMembers(List<Long> members) { this.members = members; }
}
