package org.example.backend.mappers;

import org.example.backend.dtos.CreateTaskDto;
import org.example.backend.dtos.TaskDto;
import org.example.backend.entities.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    Task createTaskDtoToTask(CreateTaskDto createTaskDto);
    
    @Mapping(target = "username", source = "user.username")
    TaskDto taskToTaskDto(Task task);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateTaskFromDto(CreateTaskDto createTaskDto, @MappingTarget Task task);
}













