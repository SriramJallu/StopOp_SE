package test;

import junit.framework.TestCase;
import logic.SuperStack;

public class SuperStackTest extends TestCase {
	
	public void testSuperStackCreation() {
		// Create superstack object
		SuperStack stack = new SuperStack();
		
		// Assert if the super stack is created
		assertNotNull(stack);
	}

}
