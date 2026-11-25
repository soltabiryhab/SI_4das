package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.service.GenericServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

abstract class AbstractGenericServiceTest<T> {

    protected JpaRepository<T, Long> repository;
    protected GenericServiceImpl<T, Long> service;

    abstract T valid();

    abstract T withId();

    abstract T invalid();

    @Test
    void createShouldSaveValidEntity() {
        T e = valid();
        when(repository.save(e)).thenReturn(e);
        assertSame(e, service.create(e));
    }

    @Test
    void createShouldRejectEntityWithId() {
        T e = withId();
        assertThrows(IllegalArgumentException.class, () -> service.create(e));
        verify(repository, never()).save(any());
    }

    @Test
    void createShouldRejectInvalidEntity() {
        T e = invalid();
        assertThrows(IllegalArgumentException.class, () -> service.create(e));
        verify(repository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnEntity() {
        T e = withId();
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void updateShouldSaveExistingEntity() {
        T existing = withId();
        T incoming = valid();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        assertSame(existing, service.update(1L, incoming));
    }

    @Test
    void updateShouldRejectInvalidEntity() {
        T existing = withId();
        T incoming = invalid();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        assertThrows(IllegalArgumentException.class, () -> service.update(1L, incoming));
        verify(repository, never()).save(any());
    }

    @Test
    void deleteShouldCallRepository() {
        when(repository.existsById(1L)).thenReturn(true);
        service.deleteById(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void deleteShouldThrowWhenNotFound() {
        when(repository.existsById(5L)).thenReturn(false);
        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(5L));
        verify(repository, never()).deleteById(any());
    }
}