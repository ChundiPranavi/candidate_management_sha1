
package com.example.candidatemanagement.controller;

import com.example.candidatemanagement.dto.CandidateRequest;
import com.example.candidatemanagement.dto.CandidateResponse;
import com.example.candidatemanagement.service.CandidateService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // Create candidate
    @PostMapping
    public ResponseEntity<CandidateResponse> createCandidate(
            @Valid @RequestBody CandidateRequest request) {
        return new ResponseEntity<>(
                candidateService.createCandidate(request),
                HttpStatus.CREATED
        );
    }

    // Get all candidates
    @GetMapping
    public ResponseEntity<List<CandidateResponse>> getAllCandidates() {
        return ResponseEntity.ok(candidateService.getAllCandidates());
    }

    // Get candidate by ID
    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponse> getCandidateById(
            @PathVariable Long id) {
        return ResponseEntity.ok(candidateService.getCandidateById(id));
    }

    // Update candidate
    @PutMapping("/{id}")
    public ResponseEntity<CandidateResponse> updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidateRequest request) {
        return ResponseEntity.ok(
                candidateService.updateCandidate(id, request)
        );
    }

    // Delete candidate
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<CandidateResponse>> searchCandidates(
            @RequestParam(required = false) String skills,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(required = false) Integer maxExperience,
            @RequestParam(required = false) String company,
            @RequestParam(required = false) String status) {

        return ResponseEntity.ok(
                candidateService.searchCandidates(
                        skills, location, minExperience,
                        maxExperience, company, status
                )
        );
    }

}
