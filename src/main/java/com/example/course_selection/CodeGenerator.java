package com.example.course_selection;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;


import java.util.Collections;

public class CodeGenerator {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/course_selection?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=utf8&useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "123456";

    private static final String PARENT_PACKAGE = "com.example.course_selection";
    private static final String PROJECT_PATH = System.getProperty("user.dir");

    public static void main(String[] args) {
        FastAutoGenerator.create(DB_URL, DB_USERNAME, DB_PASSWORD)
                .globalConfig(builder -> {
                    builder.author("李娟")
                            .outputDir(PROJECT_PATH + "/src/main/java")
                            .disableOpenDir()
                            .commentDate("yyyy-MM-dd");
                })
                .packageConfig(builder -> {
                    builder.parent(PARENT_PACKAGE)
                            .entity("entity")
                            .mapper("mapper")
                            .service("com/example/course_selection/service")
                            .serviceImpl("service.impl")
                            .controller("controller")
                            .pathInfo(Collections.singletonMap(OutputFile.xml, PROJECT_PATH + "/src/main/resources/mapper"));
                })
                .strategyConfig(builder -> {
                    builder.addInclude("student", "teacher", "course", "student_course")
                            .entityBuilder()
                            .enableLombok()
                            .enableTableFieldAnnotation()
                            .mapperBuilder()
                            .enableMapperAnnotation()
                            .serviceBuilder()
                            .formatServiceFileName("%sService")
                            .formatServiceImplFileName("%sServiceImpl")
                            .controllerBuilder()
                            .enableRestStyle();
                })
                .templateEngine(new VelocityTemplateEngine())

                .execute();

        System.out.println("代码生成完成！");
    }
}
