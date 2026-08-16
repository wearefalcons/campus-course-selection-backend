package com.example.course_selection.service.impl;

import com.example.course_selection.entity.Student;
import com.example.course_selection.mapper.StudentMapper;
import com.example.course_selection.service.StudentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 学生表 服务实现类
 * </p>
 *
 * @author 李娟
 * @since 2026-08-15
 */
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

}
