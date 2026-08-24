package com.example.taskapp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void shouldGetAllTasks() {

        Task task1 = mock(Task.class);
        Task task2 = mock(Task.class);

        when(repository.findAll()).thenReturn(List.of(task1, task2));

        List<Task> result = taskService.getAll();

        assertEquals(2, result.size());
        verify(repository).findAll();
    }

    @Test
    void shouldCreateTask() {

        Task task = mock(Task.class);

        when(repository.save(task)).thenReturn(task);

        Task result = taskService.create(task);

        assertSame(task, result);
        verify(repository).save(task);
    }

    @Test
    void shouldUpdateTask() {

        Long id = 1L;

        Task existingTask = mock(Task.class);
        Task inputTask = mock(Task.class);

        when(repository.findById(id)).thenReturn(Optional.of(existingTask));
        when(inputTask.getTitle()).thenReturn("Updated Task");
        when(inputTask.isCompleted()).thenReturn(true);
        when(repository.save(existingTask)).thenReturn(existingTask);

        Task result = taskService.update(id, inputTask);

        assertSame(existingTask, result);

        verify(repository).findById(id);
        verify(existingTask).setTitle("Updated Task");
        verify(existingTask).setCompleted(true);
        verify(repository).save(existingTask);
    }

    @Test
    void shouldDeleteTask() {

        Long id = 1L;

        taskService.delete(id);

        verify(repository).deleteById(id);
    }
}