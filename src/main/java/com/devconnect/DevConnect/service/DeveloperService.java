package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponse;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.ReplaceDeveloperRequest;

import java.util.List;

public interface DeveloperService {

    DeveloperResponse createDeveloper(CreateDeveloperRequest request);

    List<DeveloperResponse> getAllDevelopers();

    DeveloperResponse getDeveloperById(Long developerId);

    DeveloperResponse replaceDeveloper(Long developerId, ReplaceDeveloperRequest request);

    DeveloperResponse patchDeveloper(Long developerId, PatchDeveloperRequest request);

    List<DeveloperResponse> getDevelopersBySkill(String skill);
}
