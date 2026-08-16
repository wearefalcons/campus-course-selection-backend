package com.example.course_selection.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.course_selection.common.Result;
import com.example.course_selection.entity.StudentCourse;
import com.example.course_selection.service.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentCourse")
public class StudentCourseController {

    @Autowired
    private StudentCourseService studentCourseService;

    /**
     * 学生选课
     */
    @PostMapping("/select")
    public Result selectCourse(@RequestParam Long studentId, @RequestParam Long courseId) {
        studentCourseService.selectCourse(studentId, courseId);
        return Result.success();
    }

    /**
     * 学生退课
     */
    @PostMapping("/drop")
    public Result dropCourse(@RequestParam Long studentId, @RequestParam Long courseId) {
        studentCourseService.dropCourse(studentId, courseId);
        return Result.success();
    }

    /**
     * 查询学生已选课程
     */
    @GetMapping("/myCourses")
    public Result<List<StudentCourse>> getMyCourses(@RequestParam Long studentId) {
        List<StudentCourse> list = studentCourseService.list(
                new LambdaQueryWrapper<StudentCourse>()
                        .eq(StudentCourse::getStudentId, studentId)
        );
        return Result.success(list);
    }

    /**
     * 教师录入成绩
     */
    @PostMapping("/score")
    public Result updateScore(@RequestParam Long studentId,
                              @RequestParam Long courseId,
                              @RequestParam Integer score) {
        studentCourseService.updateScore(studentId, courseId, score);
        return Result.success();
    }
}
