// src/main/java/com/example/sb_exam/SbExamApplication.java
package com.example.sb_exam;

import com.example.sb_exam.entity.Clazz;
import com.example.sb_exam.entity.Student;
import com.example.sb_exam.entity.StudentStatus;
import com.example.sb_exam.repository.ClassRepository;
import com.example.sb_exam.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class SbExamApplication {

    public static void main(String[] args) {
        SpringApplication.run(SbExamApplication.class, args);
    }

    @Bean
    public CommandLineRunner demoData(ClassRepository classRepository, StudentRepository studentRepository) {
        return args -> {
            // Khởi tạo dữ liệu mẫu nếu chưa có
            if (classRepository.count() == 0) {
                Clazz a1 = new Clazz(null, "Lớp A1");
                Clazz b2 = new Clazz(null, "Lớp B2");
                Clazz c3 = new Clazz(null, "Lớp C3");

                // Sử dụng saveAll để lưu đồng thời, đảm bảo ID được tạo trước khi dùng cho Student
                List<Clazz> savedClasses = classRepository.saveAll(List.of(a1, b2, c3));

                Clazz classA1 = savedClasses.get(0);
                Clazz classB2 = savedClasses.get(1);
                Clazz classC3 = savedClasses.get(2);

                if (studentRepository.count() == 0) {
                    studentRepository.save(new Student(null, "Nguyễn Văn A", "SV001", "a.nv@example.com", StudentStatus.ACTIVE, classA1));
                    studentRepository.save(new Student(null, "Trần Thị B", "SV002", "b.tt@example.com", StudentStatus.INACTIVE, classA1));
                    studentRepository.save(new Student(null, "Lê Hoàng C", "SV003", "c.lh@example.com", StudentStatus.ACTIVE, classB2));
                    studentRepository.save(new Student(null, "Phạm Minh D", "SV004", "d.pm@example.com", StudentStatus.ACTIVE, classB2));
                    studentRepository.save(new Student(null, "Võ Quốc E", "SV005", "e.vq@example.com", StudentStatus.ACTIVE, classC3));
                }
            }
        };
    }
}