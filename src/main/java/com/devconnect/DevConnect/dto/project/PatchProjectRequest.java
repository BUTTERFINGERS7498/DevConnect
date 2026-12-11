package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Partial update for PATCH /api/v1/projects/{id}.
 * A field left out of the JSON stays unchanged. An explicit JSON null is treated
 * the same way and does not clear the stored value. Send an empty list to clear
 * skills or members, or an empty string to clear githubUrl.
 */
public class PatchProjectRequest {

    @Size(max = 200)
    private String projectTitle;

    @Size(max = 2000)
    private String description;

    private List<String> skills;

    @Positive
    private Long ownerId;

    @Size(max = 255)
    private String githubUrl;

    private List<Long> members;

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
