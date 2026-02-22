package com.dev.pmanager.domain.service;

import com.dev.pmanager.domain.entities.Project;
import com.dev.pmanager.domain.model.ProjectStatus;
import com.dev.pmanager.domain.repositories.ProjectRepository;
import com.dev.pmanager.infrastructure.dto.SaveProjectDataDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public Project createProject(SaveProjectDataDTO saveProject){

        Project project = Project.builder().
                name(saveProject.getName()).
                description(saveProject.getDescription()).
                initialDate(saveProject.getInitialDate()).
                finalDate(saveProject.getFinalDate()).
                status(ProjectStatus.PENDING).build();

        projectRepository.save(project);
        return project;
    }
}
