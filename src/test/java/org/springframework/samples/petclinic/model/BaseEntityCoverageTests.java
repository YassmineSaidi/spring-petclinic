package org.springframework.samples.petclinic.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BaseEntityCoverageTests {

	@Test
	void shouldBeNewWhenIdIsNull() {
		BaseEntity entity = new BaseEntity();
		assertTrue(entity.isNew());
	}

	@Test
	void shouldNotBeNewWhenIdIsAssigned() {
		BaseEntity entity = new BaseEntity();
		entity.setId(1);
		assertFalse(entity.isNew());
		assertEquals(1, entity.getId());
	}

}
