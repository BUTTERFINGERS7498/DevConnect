package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class ReplaceDeveloperRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    @Size(max = 1000)
    private String bio;

    @NotNull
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
