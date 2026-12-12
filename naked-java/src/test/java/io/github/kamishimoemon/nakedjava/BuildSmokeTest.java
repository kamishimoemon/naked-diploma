package io.github.kamishimoemon.nakedjava;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BuildSmokeTest {
	@Test
	void runsOnSupportedJavaVersion() {
		assertTrue(Runtime.version().feature() >= 25);
	}
}
