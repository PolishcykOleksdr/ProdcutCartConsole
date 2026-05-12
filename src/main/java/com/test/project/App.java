package com.test.project;

import com.test.project.configuration.SpringConfiguration;
import com.test.project.service.ApplicationService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfiguration.class);
        context.getBean(ApplicationService.class).startApplication();
    }
}
