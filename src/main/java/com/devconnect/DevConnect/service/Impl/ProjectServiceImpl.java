package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.PatchProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import com.devconnect.DevConnect.dto.project.ReplaceProjectRequest;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional
    public ProjectResponse createProject(CreateProjectRequest request) {
        requireDevelopers(request.getOwnerId(), request.getMembers());
        Project project = new Project();
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setSkills(copyStrings(request.getSkills()));
        project.setOwnerId(request.getOwnerId());
        project.setGithubUrl(request.getGithubUrl());
        project.setMembers(copyIds(request.getMembers()));
        return ProjectResponse.from(projectRepository.save(project));
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponse::from).toList();
    }

    @Override
    public ProjectResponse getProjectById(Long id) {
        return ProjectResponse.from(requireProject(id));
    }

    @Override
    @Transactional
    public ProjectResponse replaceProject(Long id, ReplaceProjectRequest request) {
        Project project = requireProject(id);
        requireDevelopers(request.getOwnerId(), request.getMembers());
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setSkills(copyStrings(request.getSkills()));
        project.setOwnerId(request.getOwnerId());
        project.setGithubUrl(request.getGithubUrl());
        project.setMembers(copyIds(request.getMembers()));
        return ProjectResponse.from(project);
    }

    @Override
    @Transactional
    public ProjectResponse patchProject(Long id, PatchProjectRequest request) {
        Project project = requireProject(id);
        Long ownerId = request.getOwnerId() == null ? project.getOwnerId() : request.getOwnerId();
        List<Long> members = request.getMembers() == null ? project.getMembers() : request.getMembers();
        requireDevelopers(ownerId, members);
        if (request.getProjectTitle() != null) {
            project.setProjectTitle(request.getProjectTitle());
        }
        if (request.getDescription() != null) {
            project.setDescription(request.getDescription());
        }
        if (request.getSkills() != null) {
            project.setSkills(copyStrings(request.getSkills()));
        }
        if (request.getOwnerId() != null) {
            project.setOwnerId(request.getOwnerId());
        }
        if (request.getGithubUrl() != null) {
            project.setGithubUrl(request.getGithubUrl());
        }
        if (request.getMembers() != null) {
            project.setMembers(copyIds(request.getMembers()));
        }
        return ProjectResponse.from(project);
    }

    @Override
    public List<ProjectResponse> getProjectsBySkill(String skill) {
        if (skill == null || skill.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "skill is required");
        }
        return projectRepository.findBySkillIgnoreCase(skill).stream().map(ProjectResponse::from).toList();
    }

    @Override
    public List<ProjectResponse> getProjectsByDeveloperId(Long developerId) {
        if (!developerRepository.existsById(developerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found: " + developerId);
        }
        return projectRepository.findByDeveloperId(developerId).stream().map(ProjectResponse::from).toList();
    }

    private Project requireProject(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found: " + id));
    }

    private void requireDevelopers(Long ownerId, List<Long> memberIds) {
        if (ownerId == null || !developerRepository.existsById(ownerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found: " + ownerId);
        }
        if (memberIds == null) {
            return;
        }
        for (Long memberId : memberIds) {
            if (memberId == null || !developerRepository.existsById(memberId)) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found: " + memberId);
            }
        }
    }

    private static List<String> copyStrings(List<String> values) {
        return values == null ? new ArrayList<>() : new ArrayList<>(values);
    }

    private static List<Long> copyIds(List<Long> values) {
        return values == null ? new ArrayList<>() : new ArrayList<>(values);
    }
}
