package com.portfolio.portfolio.Entity;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class PersonalDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String headLine;
    private String email;
    private String phoneNo;
    private String address;
    @Lob
    private String summary;
    private String linkedin;
    private String github;
    private String profilePic;
    @OneToMany(mappedBy = "personalDetails",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkExperience> workExperiences;
    @OneToMany(mappedBy = "personalDetails",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Projects> projects;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    public PersonalDetails(Long id, String name, String headLine, String email, String phoneNo, String address, String summary, String linkedin, String github,  String profilePic, List<WorkExperience> workExperiences, List<Projects> projects, User user) {
        this.id = id;
        this.name = name;
        this.headLine = headLine;
        this.email = email;
        this.phoneNo = phoneNo;
        this.address = address;
        this.summary = summary;
        this.linkedin = linkedin;
        this.github = github;
        this.profilePic = profilePic;
        this.workExperiences = workExperiences;
        this.projects = projects;
        this.user = user;
    }

    public PersonalDetails() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeadLine() {
        return headLine;
    }

    public void setHeadLine(String headLine) {
        this.headLine = headLine;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }



    public String getProfilePic() {
        return profilePic;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public List<WorkExperience> getWorkExperiences() {
        return workExperiences;
    }

    public void setWorkExperiences(List<WorkExperience> workExperiences) {
        this.workExperiences = workExperiences;
    }

    public List<Projects> getProjects() {
        return projects;
    }

    public void setProjects(List<Projects> projects) {
        this.projects = projects;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
