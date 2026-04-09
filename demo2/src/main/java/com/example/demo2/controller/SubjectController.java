package com.example.demo2.controller;

import com.example.demo2.Exceptions.NoSubjectFoundException;
import com.example.demo2.Exceptions.NoUpdationFoundException;
import com.example.demo2.dto.SubjectsDto;
import com.example.demo2.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/demo2/subjects")
public class SubjectController {

    @Autowired
    SubjectService service;





    @PostMapping("/registerSub")
    public ResponseEntity<SubjectsDto> registerSubject(@RequestBody SubjectsDto subject){

        SubjectsDto response = service.registerSubject(subject);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }


    @GetMapping("/allSubData")
    public ResponseEntity<List<SubjectsDto>> getAllSubData(){
        List<SubjectsDto> response = service.getAllSubjectData();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/bulkSubReg")
    public ResponseEntity<List<SubjectsDto>> bulkSubjectRegister(@RequestBody List<SubjectsDto> listOfSubject){
        List<SubjectsDto> res = service.registerBulkSubject(listOfSubject);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @GetMapping("/subject/{id}")
    public ResponseEntity<SubjectsDto> getSubjectById(@PathVariable(name = "id") Integer id) throws NoSubjectFoundException {
        SubjectsDto resBody = service.getSubjectBySubId(id);
        return ResponseEntity.status(HttpStatus.OK).body(resBody);
    }



    @GetMapping("/student/{stu_id}")
    public ResponseEntity<SubjectsDto> getSubByStuId(@PathVariable(name = "stu_id")Integer id) throws NoSubjectFoundException {
        SubjectsDto response = service.getSubByStuId(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }



    @PutMapping("/updateSubject")
    public ResponseEntity<SubjectsDto> updateSubject(@RequestBody SubjectsDto subject) throws NoSubjectFoundException, NoUpdationFoundException {
        SubjectsDto response = service.updateSubjectData(subject);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }



}
