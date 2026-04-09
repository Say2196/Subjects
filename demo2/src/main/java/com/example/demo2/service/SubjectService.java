package com.example.demo2.service;

import com.example.demo2.Exceptions.NoSubjectFoundException;
import com.example.demo2.Exceptions.NoUpdationFoundException;
import com.example.demo2.dto.SubjectsDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SubjectService {

    public SubjectsDto registerSubject(SubjectsDto subjects);
    public List<SubjectsDto> getAllSubjectData();
    public List<SubjectsDto> registerBulkSubject(List<SubjectsDto> listOfSubjects);
    public SubjectsDto getSubjectBySubId(Integer id) throws NoSubjectFoundException;
    public SubjectsDto getSubByStuId(Integer stu_id) throws NoSubjectFoundException;
    public SubjectsDto updateSubjectData(SubjectsDto subject) throws NoSubjectFoundException, NoUpdationFoundException;

}
