package com.example.KanbanBackend.project;

import com.example.KanbanBackend.projectMember.ProjectMemberDTO;
import com.example.KanbanBackend.projectMember.ProjectMemberEntity;
import com.example.KanbanBackend.user.UserEntity;
import java.util.Set;
import java.util.stream.Collectors;

public class ProjectsDtoMappers {
    //entity to dto
    public static ProjectDTO toDto(ProjectEntity projectEntity) {
        if (projectEntity == null) return null;

        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setId(projectEntity.getId());
        projectDTO.setName(projectEntity.getName());
        projectDTO.setProjectKey(projectEntity.getProjectKey());
        projectDTO.setDescription(projectEntity.getDescription());
//        projectDTO.setOwnerId(projectEntity.getOwner().getId());

        if (projectEntity.getMembers() != null) {
            Set<ProjectMemberDTO> members = projectEntity.getMembers().stream()
                    .map(member -> {
                        ProjectMemberDTO mDto = new ProjectMemberDTO();
                        mDto.setUserId(member.getUser().getId());
                        return mDto;
                    })
                    .collect(Collectors.toSet());
            projectDTO.setMembers(members);
        }

        return projectDTO;
    }

    public static ProjectEntity toEntity(ProjectDTO dto) {
        if (dto == null) return null;

        ProjectEntity project = new ProjectEntity();
        project.setName(dto.getName());
        project.setProjectKey(dto.getProjectKey());
        project.setDescription(dto.getDescription());


        Set<ProjectMemberEntity> members = project.getMembers();



        return project;
    }
}
