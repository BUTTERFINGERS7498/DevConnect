package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponse {

    private Long projectId;
    private String projectTitle;
    private String description;
    private List<String> skills;
    private Long ownerId;
    private String githubUrl;
    private List<Long> members;
    private LocalDateTime createdAt;

    public static ProjectResponse from(Project project) {
        ProjectResponse response = new ProjectResponse();
        response.projectId = project.getProjectId();
        response.projectTitle = project.getProjectTitle();
        response.description = project.getDescription();
        response.skills = project.getSkills() == null ? List.of() : List.copyOf(project.getSkills());
        response.ownerId = project.getOwnerId();
        response.githubUrl = project.getGithubUrl();
        response.members = project.getMembers() == null ? List.of() : List.copyOf(project.getMembers());
        response.createdAt = project.getCreatedAt();
        return response;
    }

    public Long getProjectId() { return projectId; }
    public String getProjectTitle() { return projectTitle; }
    public String getDescription() { return description; }
    public List<String> getSkills() { return skills; }
    public Long getOwnerId() { return ownerId; }
    public String getGithubUrl() { return githubUrl; }
    public List<Long> getMembers() { return members; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
