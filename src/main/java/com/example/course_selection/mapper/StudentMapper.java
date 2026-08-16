package com.example.course_selection.mapper;

import com.example.course_selection.entity.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 学生表 Mapper 接口
 * </p>
 *
 * @author 李娟
 * @since 2026-08-15
 */
@Mapper
public interface StudentMapper extends BaseMapper<Student> {

}
