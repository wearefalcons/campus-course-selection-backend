package com.example.course_selection.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 课程表
 * </p>
 *
 * @author 李娟
 * @since 2026-08-15
 */
@Getter
@Setter
@TableName("course")
public class Course implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 课程名称
     */
    @TableField("name")
    private String name;

    /**
     * 学分
     */
    @TableField("credit")
    private Integer credit;

    /**
     * 授课教师ID
     */
    @TableField("teacher_id")
    private Long teacherId;

    /**
     * 最大选课人数
     */
    @TableField("max_num")
    private Integer maxNum;

    /**
     * 已选人数
     */
    @TableField("selected_num")
    private Integer selectedNum;

    /**
     * 课程描述
     */
    @TableField("description")
    private String description;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;
}
