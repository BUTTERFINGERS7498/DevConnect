package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.ReplaceDeveloperRequest;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request) {
        ensureUnique(request.getEmail(), request.getPhoneNumber(), null);
        Developer developer = new Developer(request.getName(), request.getEmail(), request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setSkills(copy(request.getSkills()));
        developer.setLinkedInURL(request.getLinkedInURL());
        developer.setGitHubURL(request.getGitHubURL());
        return DeveloperResponse.from(developerRepository.save(developer));
    }

    @Override
    public List<DeveloperResponse> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperResponse::from).toList();
    }

    @Override
    public DeveloperResponse getDeveloperById(Long developerId) {
        return DeveloperResponse.from(requireDeveloper(developerId));
    }

    @Override
    @Transactional
    public DeveloperResponse replaceDeveloper(Long developerId, ReplaceDeveloperRequest request) {
        Developer developer = requireDeveloper(developerId);
        ensureUnique(request.getEmail(), request.getPhoneNumber(), developerId);
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setSkills(copy(request.getSkills()));
        developer.setLinkedInURL(request.getLinkedInURL());
        developer.setGitHubURL(request.getGitHubURL());
        return DeveloperResponse.from(developer);
    }

    @Override
    @Transactional
    public DeveloperResponse patchDeveloper(Long developerId, PatchDeveloperRequest request) {
        Developer developer = requireDeveloper(developerId);
        if (request.getEmail() != null || request.getPhoneNumber() != null) {
            ensureUnique(
                    request.getEmail() == null ? developer.getEmail() : request.getEmail(),
                    request.getPhoneNumber() == null ? developer.getPhoneNumber() : request.getPhoneNumber(),
                    developerId);
        }
        if (request.getName() != null) {
            developer.setName(request.getName());
        }
        if (request.getEmail() != null) {
            developer.setEmail(request.getEmail());
        }
        if (request.getPhoneNumber() != null) {
            developer.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getBio() != null) {
            developer.setBio(request.getBio());
        }
        if (request.getSkills() != null) {
            developer.setSkills(copy(request.getSkills()));
        }
        if (request.getLinkedInURL() != null) {
            developer.setLinkedInURL(request.getLinkedInURL());
        }
        if (request.getGitHubURL() != null) {
            developer.setGitHubURL(request.getGitHubURL());
        }
        return DeveloperResponse.from(developer);
    }

    @Override
    public List<DeveloperResponse> getDevelopersBySkill(String skill) {
        if (skill == null || skill.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "skill is required");
        }
        return developerRepository.findBySkillIgnoreCase(skill).stream().map(DeveloperResponse::from).toList();
    }

    private Developer requireDeveloper(Long developerId) {
        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found: " + developerId));
    }

    private void ensureUnique(String email, String phoneNumber, Long currentId) {
        developerRepository.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (!existing.getDeveloperId().equals(currentId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
            }
        });
        developerRepository.findByPhoneNumber(phoneNumber).ifPresent(existing -> {
            if (!existing.getDeveloperId().equals(currentId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already registered");
            }
        });
    }

    private static List<String> copy(List<String> values) {
        return values == null ? new ArrayList<>() : new ArrayList<>(values);
    }
}
