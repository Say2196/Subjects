package com.example.demo2.service;

import com.example.demo2.Exceptions.NoSubjectFoundException;
import com.example.demo2.Exceptions.NoUpdationFoundException;
import com.example.demo2.Repo.SubjectRepo;
import com.example.demo2.dto.SubjectsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class SubjectServiceImpl implements SubjectService{

    Logger LOGGER = Logger.getLogger(SubjectServiceImpl.class.getName());

    @Autowired
    SubjectRepo repo;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Cacheable(value = "subjectCache")
    public SubjectsDto registerSubject(SubjectsDto subjects) {
        SubjectsDto registedSubjects = repo.saveAndFlush(subjects);
        LOGGER.info("Subject combination registered with id: "+registedSubjects.getId()+" for student id "+registedSubjects.getStu_id());
        return registedSubjects;
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "subjectCache")
    public List<SubjectsDto> getAllSubjectData() {
        LOGGER.info("Fetching Subject combinations of students:");
        List<SubjectsDto> allSubData = repo.findAll().stream().sorted().collect(Collectors.toList());
        return allSubData;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @Cacheable(value = "subjectCache")
    public List<SubjectsDto> registerBulkSubject(List<SubjectsDto> listOfSubjects) {
        LOGGER.info("Saving list of subjects into subject database");
        List<SubjectsDto> bulkResp = repo.saveAllAndFlush(listOfSubjects);
        return bulkResp;
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "subjectCache",key = "#id")
    public SubjectsDto getSubjectBySubId(Integer id) throws NoSubjectFoundException {
        if(repo.existsById(id)){
            LOGGER.info("Subject details found with id "+id);
            SubjectsDto response = repo.findById(id).get();
            return response;
        }
        else {
            throw new NoSubjectFoundException("No subject details found with id "+id);
        }

    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "subjectCache",key = "#stu_id")
    public SubjectsDto getSubByStuId(Integer stu_id) throws NoSubjectFoundException {
        Optional<SubjectsDto> subject = repo.getSubByStuId(stu_id);

        if(subject.isPresent()){
            LOGGER.info("Subject details found for student id "+stu_id);
            SubjectsDto subResp = subject.get();
            return subResp;
        }
        else {
            LOGGER.warning("No Subject details found for student id "+stu_id);
            throw new NoSubjectFoundException("No Subject details found for student id "+stu_id);
        }

    }

    @Override
    @CachePut(value = "subjectCache")
    public SubjectsDto updateSubjectData(SubjectsDto subject) throws NoSubjectFoundException, NoUpdationFoundException {

        Optional<SubjectsDto> existingSubject = repo.findById(subject.getId());
        Optional<SubjectsDto> currentSubject = Optional.empty();
        if(existingSubject.isPresent()){
            if(!subject.equals(existingSubject.get())){
                currentSubject = Optional.of(repo.saveAndFlush(subject));
            }
            else{
                LOGGER.warning("No updation Found for subject");
                throw new NoUpdationFoundException("No updation Found for subject");
            }
            return currentSubject.get();
        }
        else{
            LOGGER.warning("No subject data found to update");
            throw new NoSubjectFoundException("No subject data found to update");
        }
    }
}
