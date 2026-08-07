package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;

import java.util.List;

public interface ResumeService{
    List<ResumeDto> getAllResumes();

    List<ResumeDto> getAllResumesByCategory(Integer id);
    
    void createResume(CreateResumeDto createResumeDto);

    void editResume(Integer id, CreateResumeDto createResumeDto);

    void deleteResume(Integer id);

    ResumeDto getResumeById(Integer id);

    List<ResumeDto> getApplicantResumes(Integer id);
}
