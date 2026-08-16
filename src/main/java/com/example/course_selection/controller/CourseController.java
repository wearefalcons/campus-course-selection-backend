package com.example.course_selection.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.course_selection.common.Result;
import com.example.course_selection.entity.Course;
import com.example.course_selection.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * 查询所有课程列表
     */
    @GetMapping("/list")
    public Result<List<Course>> list() {
        return Result.success(courseService.list());
    }

    /**
     * 根据ID查询单门课程
     */
    @GetMapping("/{id}")
    public Result<Course> getById(@PathVariable Long id) {
        return Result.success(courseService.getById(id));
    }

    /**
     * 根据课程名称模糊搜索
     */
    @GetMapping("/search")
    public Result<List<Course>> searchByName(@RequestParam String name) {
        List<Course> list = courseService.list(
                new LambdaQueryWrapper<Course>()
                        .like(Course::getName, name)
        );
        return Result.success(list);
    }

    /**
     * 新增课程（管理员用）
     */
    @PostMapping
    public Result save(@RequestBody Course course) {
        courseService.save(course);
        return Result.success();
    }

    /**
     * 修改课程信息（管理员用）
     */
    @PutMapping
    public Result update(@RequestBody Course course) {
        courseService.updateById(course);
        return Result.success();
    }

    /**
     * 根据ID删除课程（管理员用）
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        courseService.removeById(id);
        return Result.success();
    }
}
