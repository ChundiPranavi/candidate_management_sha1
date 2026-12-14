
package com.example.candidatemanagement.repository;

import com.example.candidatemanagement.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

        @Query("SELECT c FROM Candidate c WHERE " +
                "(:skills IS NULL OR LOWER(c.skills) LIKE LOWER(CONCAT('%', :skills, '%'))) AND " +
                "(:location IS NULL OR LOWER(c.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
                "(:minExperience IS NULL OR c.experience >= :minExperience) AND " +
                "(:maxExperience IS NULL OR c.experience <= :maxExperience) AND " +
                "(:company IS NULL OR LOWER(c.currentCompany) LIKE LOWER(CONCAT('%', :company, '%'))) AND " +
                "(:status IS NULL OR LOWER(c.applicationStatus) = LOWER(:status))")
        List<Candidate> searchCandidates(
                @Param("skills") String skills,
                @Param("location") String location,
                @Param("minExperience") Integer minExperience,
                @Param("maxExperience") Integer maxExperience,
                @Param("company") String company,
                @Param("status") String status
        );
}
