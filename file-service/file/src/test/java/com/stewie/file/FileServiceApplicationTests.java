package com.stewie.file;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.post-media.internal-secret=context-test-fake-secret")
class FileServiceApplicationTests {

	@Test
	void contextLoads() {
	}

}
