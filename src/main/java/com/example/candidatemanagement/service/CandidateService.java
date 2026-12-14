
package com.example.candidatemanagement.service;

import com.example.candidatemanagement.dto.CandidateRequest;
import com.example.candidatemanagement.dto.CandidateResponse;
import com.example.candidatemanagement.entity.Candidate;
import com.example.candidatemanagement.repository.CandidateRepository;
import com.example.candidatemanagement.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public CandidateResponse createCandidate(CandidateRequest request) {
        Candidate candidate = new Candidate();
        copyRequestToEntity(request, candidate);

        Candidate savedCandidate = candidateRepository.save(candidate);
        return convertToResponse(savedCandidate);
    }

    public List<CandidateResponse> getAllCandidates() {
        return candidateRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public CandidateResponse getCandidateById(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found with ID: " + id
                ));

        return convertToResponse(candidate);
    }

    public CandidateResponse updateCandidate(Long id, CandidateRequest request) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found with ID: " + id
                ));

        copyRequestToEntity(request, candidate);

        Candidate updatedCandidate = candidateRepository.save(candidate);
        return convertToResponse(updatedCandidate);
    }

    public void deleteCandidate(Long id) {
        if (!candidateRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Candidate not found with ID: " + id
            );
        }

        candidateRepository.deleteById(id);
    }

    public List<CandidateResponse> searchCandidates(
            String skills,
            String location,
            Integer minExperience,
            Integer maxExperience,
            String company,
            String status) {

        if (minExperience != null && minExperience < 0) {
            throw new IllegalArgumentException("Minimum experience cannot be negative.");
        }

        if (maxExperience != null && maxExperience < 0) {
            throw new IllegalArgumentException("Maximum experience cannot be negative.");
        }

        if (minExperience != null && maxExperience != null
                && minExperience > maxExperience) {
            throw new IllegalArgumentException(
                    "Minimum experience cannot be greater than maximum experience."
            );
        }

        return candidateRepository.searchCandidates(
                        skills, location, minExperience,
                        maxExperience, company, status)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    private void copyRequestToEntity(CandidateRequest request, Candidate candidate) {
        candidate.setFullName(request.getFullName());
        candidate.setEmail(request.getEmail());
        candidate.setPhone(request.getPhone());
        candidate.setSkills(request.getSkills());
        candidate.setExperience(request.getExperience());
        candidate.setLocation(request.getLocation());
        candidate.setCurrentCompany(request.getCurrentCompany());
        candidate.setNoticePeriod(request.getNoticePeriod());
        candidate.setApplicationStatus(request.getApplicationStatus());
    }

    private CandidateResponse convertToResponse(Candidate candidate) {
        return new CandidateResponse(
                candidate.getId(),
                candidate.getFullName(),
                candidate.getEmail(),
                candidate.getPhone(),
                candidate.getSkills(),
                candidate.getExperience(),
                candidate.getLocation(),
                candidate.getCurrentCompany(),
                candidate.getNoticePeriod(),
                candidate.getApplicationStatus()
        );
    }
}
