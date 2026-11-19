package com.turing.advancedse8.tdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Iterator;

import org.junit.jupiter.api.Test;

public class BinarySearchTreeDeleteTest {
BinarySearchTree tree =new BinarySearchTree();
	
	/*
	 * 		100
	 **/
	@Test
	void testDeleteLeafRoot()
	{
		tree.insert(100);
		
		tree.delete(100);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertNull(tree.getRoot());
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/
	 * 	 20
	 * -----------------
	 * 
	 * 		100
	 * 	
	 **/
	@Test
	void testDeleteLeafLeftChild()
	{
		tree.insert(100);
		tree.insert(20);
		
		tree.delete(20);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(100,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/\
	 * 	 20   150
	 * -----------------
	 * 
	 * 		100
	 * 			\
	 * 	         150
	 **/
	@Test
	void testDeleteLeafLeftChild2()
	{
		tree.insert(100);
		tree.insert(20);
		tree.insert(150);
		
		tree.delete(20);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(100,iterator.next().value);
		assertEquals(150,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/	\
	 * 	 20     150
	 * -----------------
	 * 
	 * 		100
	 * 		/
	 * 	  20
	 * 	
	 **/
	@Test
	void testDeleteLeafRightChild()
	{
		tree.insert(100);
		tree.insert(20);
		tree.insert(150);
		
		tree.delete(150);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(100,iterator.next().value);
		assertEquals(20,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/	\
	 * 	 60     120
	 * 	 /\
	 * 15 70	
	 * -----------------
	 * 
	 * 		100
	 * 		/	\
	 * 	 60     120
	 * 		
	 * 	
	 **/
	@Test
	void testDeleteLeafBothLeftAndRightChild()
	{
		tree.insert(100);
		tree.insert(60);
		tree.insert(120);
		tree.insert(15);
		tree.insert(70);
		
		tree.delete(15);
		tree.delete(70);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(100,iterator.next().value);
		assertEquals(60,iterator.next().value);
		assertEquals(120,iterator.next().value);
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/	
	 * 	 60     
	 * 	  
	 * -----------------
	 * 
	 * 		60
	 * 	
	 * 	
	 **/
	@Test
	void testDeleteSingleChildWhoHaveLeftChild()
	{
		tree.insert(100);
		tree.insert(60);
		
		tree.delete(100);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(60,iterator.next().value);
		
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		  \	
	 * 	      150  
	 * 	  
	 * -----------------
	 * 
	 * 		150
	 * 	
	 * 	
	 **/
	@Test
	void testDeleteSingleChildWhoHaveRightChild()
	{
		tree.insert(100);
		tree.insert(150);
		
		tree.delete(100);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(150,iterator.next().value);
		
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/  \	
	 * 	   60  120  
	 * 	  / \
	 * 	15  70
	 * 		/
	 * 		65
	 * 		 \	
	 * 	  	  68
	 * delete 70
	 * -----------------
	 * 
	 * 		100
	 * 		/  \	
	 * 	   60  120  
	 * 	  / \
	 * 	15  68
	 * 		/
	 * 		65
	 * 		
	 * 	
	 * 	
	 **/
	@Test
	void testDeleteCaseIIIPrecessor()
	{
		tree.insert(100);
		tree.insert(60);
		tree.insert(120);
		tree.insert(15);
		tree.insert(70);
		tree.insert(65);
		tree.insert(68);
		
		tree.delete(70);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(100,iterator.next().value);
		assertEquals(60,iterator.next().value);
		assertEquals(15,iterator.next().value);
		assertEquals(68,iterator.next().value);
		assertEquals(65,iterator.next().value);
		assertEquals(120,iterator.next().value);
		
		assertFalse(iterator.hasNext());
	}
	/*
	 * 		100
	 * 		/  \	
	 * 	   60  120  
	 * 	  / \
	 * 	15  70
	 * 		/
	 * 		65
	 * 		 \	
	 * 	  	  68
	 * delete 60
	 * -----------------
	 * 
	 * 		100
	 * 		/  \	
	 * 	   65  120  
	 * 	  / \
	 * 	15  70
	 * 		/
	 * 		68
	 * 	
	 * 	
	 **/
	@Test
	void testDeleteCaseIIISuccessor()
	{
		tree.insert(100);
		tree.insert(60);
		tree.insert(120);
		tree.insert(15);
		tree.insert(70);
		tree.insert(65);
		tree.insert(68);
		
		tree.delete(60);
		
		Iterator<Node> iterator = tree.preOrderIterator();
		assertEquals(100,iterator.next().value);
		assertEquals(65,iterator.next().value);
		assertEquals(15,iterator.next().value);
		assertEquals(70,iterator.next().value);
		assertEquals(68,iterator.next().value);
		assertEquals(120,iterator.next().value);
		
		assertFalse(iterator.hasNext());
	}
}
