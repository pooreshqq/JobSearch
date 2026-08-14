package kg.attractor.springhw.service;

import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;

import java.util.List;

public interface ResumeService{
    List<ResumeDto> findAllResumes();

    List<ResumeDto> findAllResumesByCategory(Integer id);
    
    void createResume(CreateResumeDto createResumeDto);

    void editResume(Integer id, CreateResumeDto createResumeDto);

    void deleteResume(Integer id);

    ResumeDto findResumeById(Integer id);

    List<ResumeDto> findApplicantResumes(Integer id);
}
