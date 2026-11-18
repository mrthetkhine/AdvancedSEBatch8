package com.turing.advancedse8.tdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Iterator;

import org.junit.jupiter.api.Test;

public class BSTPreorderTraversalTest {
	BinarySearchTree tree =new BinarySearchTree();
	
	/*
	 * 		100
	 * */
	@Test
	public void testBase()
	{
		tree.insert(100);
		Iterator<Node> iterator = tree.preOrderIterator();
		
		assertEquals(100,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/
	 * 		20
	 * */
	@Test
	public void testBaseTwo()
	{
		tree.insert(100);
		tree.insert(20);
		Iterator<Node> iterator = tree.preOrderIterator();
		
		assertEquals(100,iterator.next().value);
		assertEquals(20,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/	\
	 * 		20  150
	 * */
	@Test
	public void testWhole()
	{
		tree.insert(100);
		tree.insert(20);
		tree.insert(150);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		
		assertEquals(100,iterator.next().value);
		assertEquals(20,iterator.next().value);
		assertEquals(150,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/	\
	 * 		20  150
	 * */
	@Test
	public void testFullTree()
	{
		tree.insert(100);
		tree.insert(60);
		tree.insert(120);
		tree.insert(15);
		tree.insert(70);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		
		assertEquals(100,iterator.next().value);
		assertEquals(60,iterator.next().value);
		assertEquals(15,iterator.next().value);
		assertEquals(70,iterator.next().value);
		assertEquals(120,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
}
