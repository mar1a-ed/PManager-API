package com.dev.pmanager.infrastructure.controller;

import com.dev.pmanager.domain.entities.Project;
import com.dev.pmanager.domain.service.ProjectService;
import com.dev.pmanager.infrastructure.dto.ProjectDTO;
import com.dev.pmanager.infrastructure.dto.SaveProjectDataDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

import static com.dev.pmanager.infrastructure.controller.RestConstants.PATH_PROJECTS;

@RestController
@RequestMapping(PATH_PROJECTS)
@RequiredArgsConstructor
public class ProjectRestController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectDTO> createProject(@RequestBody SaveProjectDataDTO saveProject){
        Project p = projectService.createProject(saveProject);
        return ResponseEntity
                .created(URI.create("/projects/"+p.getId()))
                .body(ProjectDTO.create(p));
    }
}
