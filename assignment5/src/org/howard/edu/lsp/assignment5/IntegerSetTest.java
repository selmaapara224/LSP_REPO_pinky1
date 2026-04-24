package org.howard.edu.lsp.assignment5;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


public class IntegerSetTest {
	
	@Test
	void testAddAndContains() {
		IntegerSet set = new IntegerSet();
		set.add(1);
		set.add(2);
		set.add(2); //duplicate
		
		assertTrue(set.contains(1));
		assertTrue(set.contains(2));
		assertEquals(2, set.length()); //no duplicates
	}
	
	@Test
	void testRemove() {
		IntegerSet set = new IntegerSet();
		set.add(1);
		set.add(2);
		
		set.remove(1);
		
		assertFalse(set.contains(1));
		assertEquals(1, set.length());
	}
	
	@Test
	void testClearAndIsEmpty() {
		IntegerSet set = new IntegerSet();
		set.add(1);
		set.add(2);
		
		set.clear();
		
		assertTrue(set.isEmpty());
		assertEquals(0, set.length());
	}
	
	@Test
	void testLargestAndSmallest() {
		IntegerSet set = new IntegerSet();
		set.add(5);
		set.add(1);
		set.add(3);
		
		assertEquals(5, set.largest());
		assertEquals(1, set.smallest());
	}
	
	@Test
	void testLargestThrowsExceptionOnEmpty() {
		IntegerSet set = new IntegerSet();
		assertThrows(IllegalStateException.class, set::largest);
	}
	
	@Test
	void testSmallestThrowsExceptionOnEmpty() {
		IntegerSet set = new IntegerSet();
		assertThrows(IllegalStateException.class, set::smallest);
	}
	
	 @Test
	 void testEquals() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);

	     b.add(2);
	     b.add(1);

	     assertTrue(a.equals(b)); // order shouldn't matter

	     b.add(3);
	     assertFalse(a.equals(b));
	 }
	 
	 @Test
	 void testUnion() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);

	     b.add(2);
	     b.add(3);

	     IntegerSet result = a.union(b);

	     assertTrue(result.contains(1));
	     assertTrue(result.contains(2));
	     assertTrue(result.contains(3));
	     assertEquals(3, result.length());

	     // ensuring original sets are not modified
	     assertEquals(2, a.length());
	     assertEquals(2, b.length());
	 }
	 
	 @Test
	  void testIntersect() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);
	     a.add(3);

	     b.add(2);
	     b.add(3);
	     b.add(4);

	     IntegerSet result = a.intersect(b);

	     assertTrue(result.contains(2));
	     assertTrue(result.contains(3));
	     assertEquals(2, result.length());
	 }
	 
	 @Test
	  void testDiff() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);
	     a.add(3);

	     b.add(2);
	     b.add(4);

	     IntegerSet result = a.diff(b);

	     assertTrue(result.contains(1));
	     assertTrue(result.contains(3));
	     assertEquals(2, result.length());
	 }
	 
	 @Test
	  void testComplement() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);

	     b.add(2);
	     b.add(3);

	     IntegerSet result = a.complement(b); // b - a

	     assertTrue(result.contains(3));
	     assertFalse(result.contains(2));
	     assertEquals(1, result.length());
	 }

	 @Test
	  void testUnionWithEmptySet() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);

	     IntegerSet result = a.union(b);

	     assertEquals(2, result.length());
	     assertTrue(result.contains(1));
	     assertTrue(result.contains(2));
	 }
	    
	 @Test
	  void testIntersectWithNoOverlap() {
	     IntegerSet a = new IntegerSet();
	     IntegerSet b = new IntegerSet();

	     a.add(1);
	     a.add(2);

	     b.add(3);
	     b.add(4);

	     IntegerSet result = a.intersect(b);

	     assertTrue(result.isEmpty());
	 }
	    
	 @Test
	  void testDiffWithSameSet() {
	     IntegerSet a = new IntegerSet();

	     a.add(1);
	     a.add(2);

	     IntegerSet result = a.diff(a);

	     assertTrue(result.isEmpty());
	 }

	    
	 @Test
	  void testNullInputs() {
	     IntegerSet a = new IntegerSet();

	     assertThrows(IllegalArgumentException.class, () -> a.union(null));
	     assertThrows(IllegalArgumentException.class, () -> a.intersect(null));
	     assertThrows(IllegalArgumentException.class, () -> a.diff(null));
	     assertThrows(IllegalArgumentException.class, () -> a.complement(null));
	 }
	    
	 @Test
	  void testToString() {
	     IntegerSet set = new IntegerSet();
	     set.add(3);
	     set.add(1);
	     set.add(2);

	     String output = set.toString();

	     assertEquals("[1, 2, 3]", output); // sorted output
	 }

}
