package com.pabna.springJPANewOne.repositories;

import com.pabna.springJPANewOne.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
