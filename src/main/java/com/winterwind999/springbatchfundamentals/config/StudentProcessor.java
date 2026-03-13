package com.winterwind999.springbatchfundamentals.config;

import com.winterwind999.springbatchfundamentals.model.Student;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

public class StudentProcessor implements ItemProcessor<Student, Student> {

    @Override
    public @Nullable Student process(Student student) throws Exception {
        return student;
    }
}
