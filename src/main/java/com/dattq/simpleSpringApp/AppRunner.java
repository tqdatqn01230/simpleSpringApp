package com.dattq.simpleSpringApp;

import com.dattq.simpleSpringApp.service.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

@Component
public class AppRunner implements CommandLineRunner {

    @Autowired
    private SampleService sampleService;

    @Override
    public void run(String... args) throws Exception {
        Stack<String> a = new Stack<>();
        int b[] = new int[14];
        Queue<String> q = new LinkedList<>();
        sampleService.performAction();
    }
}