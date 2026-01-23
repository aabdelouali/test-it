package com.example.testit.service;

import com.example.testit.adapter.mail.MailService;
import com.example.testit.model.Task;
import com.example.testit.repository.TaskRepository;
import com.example.testit.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceUnitaireTest {

    @Mock TaskRepository taskRepo;
    @Mock UserRepository userRepo;
    @Mock MailService mailService;

    @InjectMocks TaskService service;

    @Test
    void findAll_shouldReturnAllTasks_andNotCallOtherDependencies() {
        // Arrange
        Task t1 = new Task("tache 1", "desc 1", null);
        Task t2 = new Task("tache 2", "desc 2", null);

        when(taskRepo.findAll()).thenReturn(List.of(t1, t2));

        // Act
        List<Task> resultat = service.findAll();

        // Assert (résultat)
        assertNotNull(resultat);
        assertEquals(2, resultat.size());
        assertEquals("tache 1", resultat.get(0).getTitle());
        assertEquals("desc 1", resultat.get(0).getDescription());
        assertEquals("tache 2", resultat.get(1).getTitle());
        assertEquals("desc 2", resultat.get(1).getDescription());

        // Assert (interactions)
        verify(taskRepo, times(1)).findAll();
        verifyNoInteractions(userRepo);
        verifyNoInteractions(mailService);
        verifyNoMoreInteractions(taskRepo);
    }
}
