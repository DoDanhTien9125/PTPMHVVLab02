package com.example.dodanhtien132.course_service.Repository;
import com.example.dodanhtien132.course_service.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByTenMonHocIgnoreCase(String tenMonHoc);
}