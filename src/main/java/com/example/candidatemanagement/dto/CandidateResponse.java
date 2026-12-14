
package com.example.candidatemanagement.dto;

public class CandidateResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String skills;
    private Integer experience;
    private String location;
    private String currentCompany;
    private String noticePeriod;
    private String applicationStatus;

    public CandidateResponse() {
    }

    public CandidateResponse(Long id, String fullName, String email,
                             String phone, String skills, Integer experience,
                             String location, String currentCompany,
                             String noticePeriod, String applicationStatus) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.skills = skills;
        this.experience = experience;
        this.location = location;
        this.currentCompany = currentCompany;
        this.noticePeriod = noticePeriod;
        this.applicationStatus = applicationStatus;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public Integer getExperience() { return experience; }
    public void setExperience(Integer experience) { this.experience = experience; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCurrentCompany() { return currentCompany; }
    public void setCurrentCompany(String currentCompany) { this.currentCompany = currentCompany; }

    public String getNoticePeriod() { return noticePeriod; }
    public void setNoticePeriod(String noticePeriod) { this.noticePeriod = noticePeriod; }

    public String getApplicationStatus() { return applicationStatus; }
    public void setApplicationStatus(String applicationStatus) { this.applicationStatus = applicationStatus; }
}
