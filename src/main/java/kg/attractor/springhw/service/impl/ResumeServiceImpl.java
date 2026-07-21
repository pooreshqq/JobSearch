package kg.attractor.springhw.service.impl;

import kg.attractor.springhw.dao.ResumeDao;
import kg.attractor.springhw.dao.UserDao;
import kg.attractor.springhw.dto.CreateResumeDto;
import kg.attractor.springhw.dto.ResumeDto;
import kg.attractor.springhw.dto.UserDto;
import kg.attractor.springhw.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {
    private final ResumeDao resumeDao;
    private final UserDao userDao;

    @Override
    public List<ResumeDto> getAllResumes() {
        var resumes = resumeDao.findAllResumes();

        return resumes.stream().map(e -> (
                ResumeDto.builder()
                        .id(e.getId())
                        .applicantId(e.getApplicantId())
                        .name(e.getName())
                        .categoryId(e.getCategoryId())
                        .salary(e.getSalary())
                        .isActive(e.isActive())
                        .createdDate(e.getCreatedDate())
                        .updateTime(e.getUpdateTime())
                ).build())
                .toList();
    }

    @Override
    public List<ResumeDto> getAllResumesByCategory(Integer id) {
        var resumes = resumeDao.findResumesByCategory(id);

        return resumes.stream().map(e -> (
                        ResumeDto.builder()
                                .id(e.getId())
                                .applicantId(e.getApplicantId())
                                .name(e.getName())
                                .categoryId(e.getCategoryId())
                                .salary(e.getSalary())
                                .isActive(e.isActive())
                                .createdDate(e.getCreatedDate())
                                .updateTime(e.getUpdateTime())
                ).build())
                .toList();
    }

    @Override
    public void createResume(CreateResumeDto createResumeDto) {
        resumeDao.createResume(createResumeDto);
    }

    @Override
    public void editResume(Integer id, CreateResumeDto createResumeDto) {
        resumeDao.editResume(id, createResumeDto);
    }

    @Override
    public void deleteResume(Integer id) {
        resumeDao.deleteResume(id);
    }
}
