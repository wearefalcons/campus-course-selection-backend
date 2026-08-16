package com.example.course_selection.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.course_selection.dto.LoginDTO;
import com.example.course_selection.entity.Student;
import com.example.course_selection.entity.Teacher;
import com.example.course_selection.mapper.StudentMapper;
import com.example.course_selection.mapper.TeacherMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginService {

    // 管理员固定账号密码
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "123456";

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private TeacherMapper teacherMapper;

    public Map<String, Object> login(LoginDTO dto) {
        Map<String, Object> result = new HashMap<>();

        switch (dto.getRole()) {
            case "admin":
                if (ADMIN_USERNAME.equals(dto.getUsername())
                        && ADMIN_PASSWORD.equals(dto.getPassword())) {
                    result.put("userId", 0L);
                    result.put("username", ADMIN_USERNAME);
                    result.put("role", "admin");
                    return result;
                }
                throw new RuntimeException("管理员账号或密码错误");

            case "student":
                Student student = studentMapper.selectOne(
                        new LambdaQueryWrapper<Student>()
                                .eq(Student::getSno, dto.getUsername())
                );
                if (student == null) throw new RuntimeException("学生账号不存在");
                if (!student.getPassword().equals(dto.getPassword())) throw new RuntimeException("密码错误");
                result.put("userId", student.getId());
                result.put("username", student.getName());
                result.put("role", "student");
                return result;

            case "teacher":
                Teacher teacher = teacherMapper.selectOne(
                        new LambdaQueryWrapper<Teacher>()
                                .eq(Teacher::getTno, dto.getUsername())
                );
                if (teacher == null) throw new RuntimeException("教师账号不存在");
                if (!teacher.getPassword().equals(dto.getPassword())) throw new RuntimeException("密码错误");
                result.put("userId", teacher.getId());
                result.put("username", teacher.getName());
                result.put("role", "teacher");
                return result;

            default:
                throw new RuntimeException("角色类型错误");
        }
    }
}
