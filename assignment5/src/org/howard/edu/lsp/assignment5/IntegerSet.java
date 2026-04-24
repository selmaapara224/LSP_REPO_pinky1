package org.howard.edu.lsp.assignment5;

import java.util.ArrayList;
import java.util.Collections;

import org.howard.edu.lsp.assignment5.IntegerSet;

public class IntegerSet {
	private ArrayList<Integer> set;
	
	/**
	 * Constructor
	 */
	public IntegerSet() {
		set = new ArrayList<>();
	}
	
	/**
	 * Clears the set
	 */
	public void clear() {
		set.clear();
	}
	
	/**
	 *  Returns number of elements
	 * @return
	 */
	public int length() {
		return set.size();
	}	
	
	/**
	 *  Proper equals override - order-independent
	 *  @param obj - the object to compare w/
	 *
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof IntegerSet)) return false;
		
		IntegerSet b = (IntegerSet) obj;
		
		if (this.length() != b.length()) return false;
		
		for (int val : set) {
			if (!b.contains(val)) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * checking if value exists
	 * @param value - the value to check for
	 * @return true if the value is present and false if not
	 */
	public boolean contains(int value) {
		return set.contains(value);
	}
	
	/**
	 *  returns largest value
	 * @return
	 */
	public int largest() {
		if (set.isEmpty()) {
			throw new IllegalStateException("Set is empty");
		}
		return Collections.max(set);
	}
	
	/**
	 * returns smallest value
	 * @return
	 */
	public int smallest() {
		if (set.isEmpty()) {
			throw new IllegalStateException("Set is empty");
		}
		return Collections.min(set);
	}
	
	/**
	 *  adds element - no duplicates
	 * @param item - the integer to add
	 */
	public void add(int item) {
		if (!set.contains(item)) {
			set.add(item);
		}
	}

	/**
	 * removes element
	 * @param item - the integer to remove
	 */
	public void remove(int item) {
		set.remove(Integer.valueOf(item));
	}
	
	/**
	 * union (all unique elements from both sets)
	 * @param intSetb - the other set involved
	 * @return a new IntegerSet that is the union of setB and THIS set
	 * @throws IllegalArgumentException if the input set is null
	 */
	public IntegerSet union(IntegerSet intSetb) {
		if (intSetb == null) {
			throw new IllegalArgumentException("Set cannot be null");
		}
		
		IntegerSet result = new IntegerSet();
		
		result.set.addAll(this.set); // add all values from initial set
		
		
		for (int val : intSetb.set) { // values in setB
			if (!result.set.contains(val)) {
				result.add(val);
			}		
		}
		return result;
	}
	
	/**
	 * intersection (common elements of both sets)
	 * @param intSetb - the other set involved
	 * @return a new IntegerSet that is the intersection of setB and THIS set
	 * @throws an IllegalArgumentException if the input set is null
	 */
	public IntegerSet intersect(IntegerSet intSetb) {
		if (intSetb == null) {
			throw new IllegalArgumentException("Set cannot be null");
		}
		
		IntegerSet result = new IntegerSet();
		
		result.set.addAll(this.set);
		result.set.retainAll(intSetb.set);
		
		return result;
	}
	
	/**
	 * difference (elements in initial set but NOT in set B
	 * @param intSetb - the other set involved
	 * @return a new IntegerSet representing the difference
	 * @throws IllegalArgumentException if the input set is null
	 */
	public IntegerSet diff(IntegerSet intSetb) {
		if (intSetb == null) {
			throw new IllegalArgumentException("Set cannot be null");
		}
		
		IntegerSet result = new IntegerSet();
		
		result.set.addAll(this.set);
		result.set.removeAll(intSetb.set);
		
		return result;
	}
	
	/**
	 *  complement (elements in set B but not in initial set)
	 * @param intSetb - the other set involved
	 * @return a new IntegerSet representing the complement
	 * @throws IllegalArgumentException if the input set is null
	 */
	public IntegerSet complement(IntegerSet intSetb) {
		if (intSetb == null) {
			throw new IllegalArgumentException("Set cannot be null");
		}
		
		return intSetb.diff(this);
	}
	
	/**
	 * checking if set is empty
	 * @return true if the set contains no elements, false otherwise
	 */
	public boolean isEmpty() {
		return set.isEmpty();
	}
	
	/**
	 *  converting to string
	 *  @return a string representing the set
	 */
	@Override
	public String toString() {
		ArrayList<Integer> temp = new ArrayList<>(set);
		Collections.sort(temp);
		return temp.toString();
	}
}
