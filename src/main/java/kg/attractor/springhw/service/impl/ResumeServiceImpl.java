package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.ResumeDao;
import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.model.Resume;
import kg.attractor.springhw.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {
    private final ResumeDao resumeDao;

    @Override
    public List<ResumeDto> findAllResumes() {
        return resumeDao.findAllResumes()
                .stream()
                .map(this::resumeMapper)
                .toList();
    }

    @Override
    public ResumeDto findResumeById(Integer resumeId) {
        return resumeMapper(resumeDao.findResumeById(resumeId).orElseThrow(ResumeNotFoundException::new));
    }

    @Override
    public List<ResumeDto> findApplicantResumes(Integer applicantId) {

        return resumeDao.findApplicantResumes(applicantId)
                .stream()
                .map(this::resumeMapper)
                .toList();
    }

    @Override
    public List<ResumeDto> findAllResumesByCategory(Integer categoryId) {
        return resumeDao.findResumesByCategory(categoryId)
                .stream()
                .map(this::resumeMapper)
                .toList();
    }

    @Override
    public void createResume(CreateResumeDto createResumeDto) {
        resumeDao.createResume(createResumeDto);
    }

    @Override
    public void editResume(Integer resumeId, CreateResumeDto createResumeDto) {
        resumeDao.editResume(resumeId, createResumeDto);
    }

    @Override
    public void deleteResume(Integer resumeId) {
        resumeDao.findResumeById(resumeId).orElseThrow(ResumeNotFoundException::new);

        resumeDao.deleteResume(resumeId);
    }

    private ResumeDto resumeMapper(Resume resume){
        return ResumeDto.builder()
                .id(resume.getId())
                .applicantId(resume.getApplicantId())
                .name(resume.getName())
                .categoryId(resume.getCategoryId())
                .salary(resume.getSalary())
                .isActive(resume.getIsActive())
                .createdDate(resume.getCreatedDate())
                .updateTime(resume.getUpdateTime())
                .build();
    }
}
