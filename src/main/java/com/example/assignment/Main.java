package com.example.assignment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        // 从 XML 文件加载 Spring ApplicationContext
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // 获取 Student bean
        Student student = (Student) context.getBean("studentBean");

        // 调用输出方法
        student.displayInfo();
    }
}