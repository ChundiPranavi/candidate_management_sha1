
package com.example.candidatemanagement.service;

import com.example.candidatemanagement.dto.CandidateRequest;
import com.example.candidatemanagement.dto.CandidateResponse;
import com.example.candidatemanagement.entity.Candidate;
import com.example.candidatemanagement.exception.ResourceNotFoundException;
import com.example.candidatemanagement.repository.CandidateRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CandidateServiceTest {

    @Mock
    private CandidateRepository candidateRepository;

    @InjectMocks
    private CandidateService candidateService;

    private Candidate candidate;

    @BeforeEach
    void setUp() {
        candidate = new Candidate();
        candidate.setId(1L);
        candidate.setFullName("Pranavi");
        candidate.setEmail("pranavi@example.com");
        candidate.setExperience(2);
        candidate.setSkills("Java, Spring Boot");
        candidate.setLocation("Hyderabad");
    }

    @Test
    void getCandidateById_ShouldReturnCandidate_WhenCandidateExists() {
        when(candidateRepository.findById(1L))
                .thenReturn(Optional.of(candidate));

        var response = candidateService.getCandidateById(1L);

        assertNotNull(response);
        assertEquals("Pranavi", response.getFullName());
        assertEquals("pranavi@example.com", response.getEmail());
    }

    @Test
    void getCandidateById_ShouldThrowException_WhenCandidateDoesNotExist() {
        when(candidateRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> candidateService.getCandidateById(1L));
    }

    @Test
    void createCandidate_ShouldSaveCandidate() {
        CandidateRequest request = new CandidateRequest();
        request.setFullName("Pranavi");
        request.setEmail("pranavi@example.com");
        request.setExperience(2);
        request.setSkills("Java, Spring Boot");

        when(candidateRepository.save(any(Candidate.class)))
                .thenReturn(candidate);

        var response = candidateService.createCandidate(request);

        assertNotNull(response);
        assertEquals("Pranavi", response.getFullName());
        verify(candidateRepository, times(1))
                .save(any(Candidate.class));
    }

    @Test
    void deleteCandidate_ShouldDeleteCandidate_WhenCandidateExists() {
        when(candidateRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> candidateService.deleteCandidate(1L));

        verify(candidateRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteCandidate_ShouldThrowException_WhenCandidateDoesNotExist() {
        when(candidateRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class,
                () -> candidateService.deleteCandidate(1L));

        verify(candidateRepository, never()).deleteById(1L);
    }

    @Test
    void searchCandidatesShouldReturnMatchingCandidates() {
        when(candidateRepository.searchCandidates(
                "Java", "Hyderabad", 2, null, null, null))
                .thenReturn(List.of(candidate));

        List<CandidateResponse> result = candidateService.searchCandidates(
                "Java", "Hyderabad", 2, null, null, null);

        assertEquals(1, result.size());
        assertEquals("Pranavi", result.get(0).getFullName());

        verify(candidateRepository).searchCandidates(
                "Java", "Hyderabad", 2, null, null, null);
    }

    @Test
    void updateCandidateShouldReturnUpdatedCandidate() {
        CandidateRequest request = new CandidateRequest();
        request.setFullName("Pranavi Updated");
        request.setEmail("pranavi@example.com");
        request.setExperience(3);

        when(candidateRepository.findById(1L))
                .thenReturn(Optional.of(candidate));
        when(candidateRepository.save(any(Candidate.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CandidateResponse result =
                candidateService.updateCandidate(1L, request);

        assertEquals("Pranavi Updated", result.getFullName());
        assertEquals(3, result.getExperience());
    }

    @Test
    void searchCandidatesShouldReturnEmptyListWhenNoMatch() {
        when(candidateRepository.searchCandidates(
                "Python", null, null, null, null, null))
                .thenReturn(Collections.emptyList());

        List<CandidateResponse> result =
                candidateService.searchCandidates(
                        "Python", null, null, null, null, null);

        assertTrue(result.isEmpty());
    }

    @Test
    void searchCandidatesShouldThrowExceptionForNegativeMinimumExperience() {
        assertThrows(IllegalArgumentException.class,
                () -> candidateService.searchCandidates(
                        null, null, -1, null, null, null));

        verifyNoInteractions(candidateRepository);
    }

    @Test
    void searchCandidatesShouldThrowExceptionForInvalidExperienceRange() {
        assertThrows(IllegalArgumentException.class,
                () -> candidateService.searchCandidates(
                        null, null, 5, 2, null, null));

        verifyNoInteractions(candidateRepository);
    }

    @Test
    void getAllCandidatesShouldReturnCandidates() {
        when(candidateRepository.findAll())
                .thenReturn(List.of(candidate));

        List<CandidateResponse> result =
                candidateService.getAllCandidates();

        assertEquals(1, result.size());
        assertEquals("Pranavi", result.get(0).getFullName());
    }
}
