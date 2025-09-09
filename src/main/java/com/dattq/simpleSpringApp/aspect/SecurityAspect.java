package com.dattq.simpleSpringApp.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

//    @Before("execution(* com.dattq.simpleSpringApp.service.SampleService.performAction(..))")
//    public void checkSecurity() {
//        System.out.println("SecurityAspect: Before method execution");
//    }
//
//    @Before("execution(* com.dattq.simpleSpringApp.service.SampleService.performAction(..))")
//    public void logBefore() {
//        System.out.println("LoggingAspect: Before method execution");
//    }
}