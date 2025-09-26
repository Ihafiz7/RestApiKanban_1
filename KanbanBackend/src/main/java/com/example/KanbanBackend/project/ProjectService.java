package com.example.KanbanBackend.project;

import com.example.KanbanBackend.user.UserEntity;
import com.example.KanbanBackend.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService (ProjectRepository projectRepository, UserRepository userRepository){
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ProjectDTO create(ProjectDTO projectDTO){
//        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//        String userId;
//        if (principal instanceof UserEntity) {
//            userId = ((UserEntity) principal).getId();
//        } else {
//            userId = principal.toString();
//        }
//
//        UserEntity owner = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("Logged-in user not found"));
//
//        ProjectEntity project = ProjectsDtoMappers.toEntity(projectDTO);
//        project.setOwner(owner);
//
//        ProjectEntity saved = projectRepository.save(project);
//
//        return ProjectsDtoMappers.toDto(saved);

        ProjectEntity project = ProjectsDtoMappers.toEntity(projectDTO);
        projectRepository.save(project);
        return ProjectsDtoMappers.toDto(project);
    }

    public List<ProjectDTO> findAll(){
        return projectRepository.findAll().stream().map(ProjectsDtoMappers::toDto).collect(Collectors.toList());
    }


    public ProjectDTO getProjectById(Long id){
        return projectRepository.findById(id).map(ProjectsDtoMappers::toDto).orElseThrow(() ->
                new RuntimeException("Student not found with id: " + id));
    }

    public void deleteById(Long id){
        if(!projectRepository.existsById(id)){
            throw new RuntimeException("NOT Found " + id);
        }
        projectRepository.deleteById(id);
    }
}
