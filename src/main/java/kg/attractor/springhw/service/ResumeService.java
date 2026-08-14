package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;

import java.util.List;

public interface ResumeService{
    List<ResumeDto> findAllResumes();

    List<ResumeDto> findAllResumesByCategory(Integer categoryId);
    
    void createResume(CreateResumeDto createResumeDto);

    void editResume(Integer resumeId, CreateResumeDto createResumeDto);

    void deleteResume(Integer resumeId);

    ResumeDto findResumeById(Integer resumeId);

    List<ResumeDto> findApplicantResumes(Integer applicantId);
}
