package com.viptechhub.learningspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viptechhub.learningspringboot.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

	Student getByName(String name);

}
