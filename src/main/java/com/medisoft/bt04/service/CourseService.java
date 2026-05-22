package com.medisoft.bt04.service;


import com.medisoft.bt04.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CourseService {

    // Dữ liệu mô phỏng — thay bằng JPA Repository trong production
    private static final Map<Long, String> COURSES = new HashMap<>();

    static {
        COURSES.put(1L, "Lập trình Java cơ bản");
        COURSES.put(2L, "Spring Boot nâng cao");
        COURSES.put(3L, "Spring AOP chuyên sâu");
    }

    public String findById(Long id) {
        String course = COURSES.get(id);
        if (course == null) {
            throw new ResourceNotFoundException("Course", id);
        }
        return course;
    }

    public String findLesson(Long courseId, Long lessonId) {

        findById(courseId);

        if (lessonId > 5) {
            throw new ResourceNotFoundException("Lesson", lessonId);
        }
        return String.format("Nội dung bài học %d của khóa %d", lessonId, courseId);
    }
}
