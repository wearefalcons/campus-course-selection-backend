package com.example.course_selection.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 学生表
 * </p>
 *
 * @author 李娟
 * @since 2026-08-15
 */
@Getter
@Setter
@TableName("student")
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 学号
     */
    @TableField("sno")
    private String sno;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;

    /**
     * 密码，默认123456
     */
    @TableField("password")
    private String password;

    /**
     * 班级
     */
    @TableField("clazz")
    private String clazz;
}
