package com.winterwind999.springbatchfundamentals.repository;

import com.winterwind999.springbatchfundamentals.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
