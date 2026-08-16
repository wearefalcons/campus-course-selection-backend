package com.example.course_selection.mapper;

import com.example.course_selection.entity.StudentCourse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 学生选课表 Mapper 接口
 * </p>
 *
 * @author 李娟
 * @since 2026-08-15
 */
@Mapper
public interface StudentCourseMapper extends BaseMapper<StudentCourse> {

}
