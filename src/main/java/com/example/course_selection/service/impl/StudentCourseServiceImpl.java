package com.example.course_selection.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.course_selection.entity.Course;
import com.example.course_selection.entity.StudentCourse;
import com.example.course_selection.mapper.CourseMapper;
import com.example.course_selection.mapper.StudentCourseMapper;
import com.example.course_selection.service.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentCourseServiceImpl extends ServiceImpl<StudentCourseMapper, StudentCourse> implements StudentCourseService {

    @Autowired
    private CourseMapper courseMapper;

    /**
     * 学生选课
     *
     * @param studentId 学生ID
     * @param courseId  课程ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void selectCourse(Long studentId, Long courseId) {
        // 1. 判断课程是否存在
        Course course = courseMapper.selectById(courseId);
        if (course == null) throw new RuntimeException("课程不存在");

        // 2. 判断是否已选过该课程
        Long count = this.count(
                new LambdaQueryWrapper<StudentCourse>()
                        .eq(StudentCourse::getStudentId, studentId)
                        .eq(StudentCourse::getCourseId, courseId)
        );
        if (count > 0) throw new RuntimeException("已选过该课程，请勿重复选课");

        // 3. 判断课程是否已满
        if (course.getSelectedNum() >= course.getMaxNum()) {
            throw new RuntimeException("课程选课人数已满");
        }

        // 4. 新增选课记录
        StudentCourse studentCourse = new StudentCourse();
        studentCourse.setStudentId(studentId);
        studentCourse.setCourseId(courseId);
        this.save(studentCourse);

        // 5. 课程已选人数+1
        course.setSelectedNum(course.getSelectedNum() + 1);
        courseMapper.updateById(course);
    }

    /**
     * 学生退课
     *
     * @param studentId 学生ID
     * @param courseId  课程ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void dropCourse(Long studentId, Long courseId) {
        // 1. 判断是否选了该课程
        StudentCourse studentCourse = this.getOne(
                new LambdaQueryWrapper<StudentCourse>()
                        .eq(StudentCourse::getStudentId, studentId)
                        .eq(StudentCourse::getCourseId, courseId)
        );
        if (studentCourse == null) throw new RuntimeException("未选择该课程，无法退课");

        // 2. 删除选课记录
        this.removeById(studentCourse.getId());

        // 3. 课程已选人数-1
        Course course = courseMapper.selectById(courseId);
        if (course != null && course.getSelectedNum() > 0) {
            course.setSelectedNum(course.getSelectedNum() - 1);
            courseMapper.updateById(course);
        }
    }

    /**
     * 教师录入学生课程成绩
     */
    @Override
    public void updateScore(Long studentId, Long courseId, Integer score) {
        // 1. 校验分数范围
        if (score == null || score < 0 || score > 100) {
            throw new RuntimeException("成绩必须在0-100分之间");
        }

        // 2. 查询选课记录是否存在
        StudentCourse studentCourse = this.getOne(
                new LambdaQueryWrapper<StudentCourse>()
                        .eq(StudentCourse::getStudentId, studentId)
                        .eq(StudentCourse::getCourseId, courseId)
        );
        if (studentCourse == null) {
            throw new RuntimeException("该学生未选择此课程，无法录入成绩");
        }

        // 3. 更新成绩
        studentCourse.setScore(score);
        this.updateById(studentCourse);
    }
}



