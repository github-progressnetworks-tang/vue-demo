package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class VueDemoApplicationTests {

	 @Test
	    public void contextLoads() {
	        // 这是一个简单的测试，应该总是通过
	        assertTrue(true, "简单测试通过");
	    }

}
