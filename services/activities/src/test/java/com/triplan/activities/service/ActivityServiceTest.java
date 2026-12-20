package com.triplan.activities.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.triplan.activities.exception.ActivityNotFoundException;
import com.triplan.activities.model.Activity;
import com.triplan.activities.repository.ActivityRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ActivityServiceTest {

    @Mock
    private ActivityRepository repository;

    @InjectMocks
    private ActivityService service;

    @Test
    void search_byCity_callsTheRightFilter() {
        when(repository.findByCityIgnoreCase("Paris")).thenReturn(List.of(new Activity()));

        List<Activity> result = service.search("Paris", null);

        assertEquals(1, result.size());
        verify(repository).findByCityIgnoreCase("Paris");
    }

    @Test
    void findById_unknownId_throwsException() {
        when(repository.findById("x")).thenReturn(Optional.empty());

        assertThrows(ActivityNotFoundException.class, () -> service.findById("x"));
    }

    @Test
    void create_ignoresProvidedId() {
        Activity a = new Activity();
        a.setId("fake-id");
        when(repository.save(a)).thenReturn(a);

        Activity created = service.create(a);

        assertNull(created.getId());
    }
}