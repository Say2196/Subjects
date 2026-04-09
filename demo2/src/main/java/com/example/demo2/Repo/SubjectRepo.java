package com.example.demo2.Repo;

import com.example.demo2.dto.SubjectsDto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepo extends JpaRepository<SubjectsDto,Integer> {



    @Query(value = "SELECT * FROM Subjects WHERE stu_id = :stu_id",nativeQuery = true)
    public Optional<SubjectsDto> getSubByStuId(@Param(value = "stu_id") Integer stu_id);

}
