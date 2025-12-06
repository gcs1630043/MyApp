package com.example.demo.controller;

import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Aspect
@Configuration
public class AspectLogging {

	private final Logger filelogger = LoggerFactory.getLogger(this.getClass());
	
	@Pointcut(" within(com.example.demo.controller..*)" )
	private void applicationPackagePointcut() {
		
	}
	
	@Around("applicationPackagePointcut()")
	public Object aroundAll(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
		MethodSignature methodSignature = (MethodSignature) proceedingJoinPoint.getSignature();
		String className = methodSignature.getDeclaringType().getSimpleName();
		String methodName = methodSignature.getName();
		filelogger.info("Entered: {} method of {}", methodName, className);
		Object result = proceedingJoinPoint.proceed();
		filelogger.info("Exited: {} method of {}", methodName, className);
		return result;

	}
	
	@AfterReturning(pointcut ="applicationPackagePointcut()",returning = "result" )
	public void afterReturning(JoinPoint point,Object result) {
		String response=null;
		ObjectMapper om=new ObjectMapper();
		try {
			response=om.writeValueAsString(result);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		filelogger.info("Response is :{}",response);
	}
}
