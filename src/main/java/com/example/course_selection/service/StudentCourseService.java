package com.example.course_selection.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.course_selection.entity.StudentCourse;

public interface StudentCourseService extends IService<StudentCourse> {
    void selectCourse(Long studentId, Long courseId);
    void dropCourse(Long studentId, Long courseId);
    /**
     * 教师录入学生课程成绩
     */
    void updateScore(Long studentId, Long courseId, Integer score);

}

