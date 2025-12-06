package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.example.demo.controller.Controller;

/*
 * @RunWith(SpringRunner.class)
 * 
 * @SpringBootTest public class DemoApplicationTests {
 * 
 * static Controller com= new Controller();
 * 
 * 
 * 
 * @Before
 * 
 * @Test public void beforeAll() { String proxy = com.show();
 * System.out.println(proxy); }
 * 
 * 
 * @BeforeClass public static void before() { String str = com.dbconnection();
 * System.out.println(str);
 * assertThat("Connecting to the data base ....").isEqualTo(com.dbconnection());
 * }
 * 
 * 
 * 
 * 
 * @Test public void sum() { int sum=com.add(4, 7); assertEquals(11, sum);; }
 * 
 * @Test public void compare() { assertThat(com.compare(3, 3)).isTrue(); }
 * 
 * @AfterClass public static void compare1() { assertThat(com.compare(3,
 * 3)).isTrue(); }
 * 
 * }
 */