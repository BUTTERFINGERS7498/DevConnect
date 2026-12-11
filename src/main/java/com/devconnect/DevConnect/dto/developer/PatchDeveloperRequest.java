package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Partial update for PATCH /api/v1/developers/{id}.
 * A field left out of the JSON stays unchanged. An explicit JSON null is treated
 * the same way and does not clear the stored value. Send an empty list to clear
 * skills, or an empty string to clear linkedInURL or gitHubURL.
 */
public class PatchDeveloperRequest {

    @Size(max = 100)
    private String name;

    @Email
    private String email;

    private String phoneNumber;

    @Size(max = 1000)
    private String bio;

    private List<String> skills;

    @Size(max = 255)
    private String linkedInURL;

    @Size(max = 255)
    private String gitHubURL;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public String getLinkedInURL() { return linkedInURL; }
    public void setLinkedInURL(String linkedInURL) { this.linkedInURL = linkedInURL; }
    public String getGitHubURL() { return gitHubURL; }
    public void setGitHubURL(String gitHubURL) { this.gitHubURL = gitHubURL; }
}
