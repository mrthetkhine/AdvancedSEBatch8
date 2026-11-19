package com.turing.advancedse8.tdd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BinarySearchTree {

	Node root;
	
	public Node insert(int value) {
		Node node = new  Node(value);
		if(this.root== null)
		{
			this.root = node;
		}
		else
		{
			Node current = this.root;
			Node parent = null;
			while(current != null)
			{
				if(value <  current.value)
				{
					parent = current;
					current = current.getLeft();
				}
				else if(value > current.value)
				{
					parent = current;
					current = current.getRight();
				}
			}
			node.setParent(parent);
			if(value< parent.value)
			{
				parent.setLeft(node);
			}
			else if(value > parent.value)
			{
				parent.setRight(node);
			}
			
		}
		return node;
	}
	public Node getRoot() {
		return root;
	}
	public Node search(int value) {
		Node current = this.root;
		while(current != null)
		{
			if(current.value==value)
			{
				return current;
			}
			else if(value <  current.value)
			{
				current = current.getLeft();
			}
			else if(value > current.value)
			{
				current = current.getRight();
			}
		}
		return null;
	}
	public Iterator<Node> preOrderIterator() {
		
		return new PreorderIterator();
	}
	class PreorderIterator implements Iterator<Node>
	{

		List<Node> list =new ArrayList<Node>();
		
		PreorderIterator()
		{
			this.preorder(root);
		}
		void preorder(Node node)
		{
			if(node !=null)//root
			{
				list.add(node);
				if(node.getLeft()!=null)
				{
					this.preorder(node.getLeft());
				}
				if(node.getRight()!=null)
				{
					this.preorder(node.getRight());
				}
			}
		}
		@Override
		public boolean hasNext() {
			
			return list.size()>0;
		}

		@Override
		public Node next() {
			Node node = list.get(0);
			list.remove(0);
			return node;
		}
	
	}
	public void delete(int value) {
		Node node = this.search(value);
		if(node== this.getRoot() && node.isLeaf())
		{
			this.root= null;
		}
		else if(node.isLeaf())
		{
			this.deleteLeafNode(node);
		}
		else if(node.haveSingleChild())//Case II
		{
			this.deleteSingleChild(node);
		}
		else //Case III
		{
			System.out.println("Case III");
			this.deleteNonSingleChild(node);
		}
	}
	private void deleteNonSingleChild(Node node) {
		if(node.getRight()!=null)//Successor case
		{
			System.out.println("Successor");
			this.replaceWithSuccessor(node);
		}
		else//predecessor
		{
			//System.out.println("predecessor case");
			this.replaceWithPredecessor(node);
		}
	}
	private void replaceWithPredecessor(Node node) {
		Node predecessor = node.left;
		while(predecessor.getRight()!=null)
		{
			predecessor = predecessor.getRight();
		}
		//System.out.println("Predecessor "+predecessor.value);
		int temp = predecessor.value;
		this.delete(temp);
		node.value = temp;
	}
	private void replaceWithSuccessor(Node node) {
		Node successor = node.right;
		while(successor.getLeft() != null)
		{
			successor = successor.getLeft();
		}
		int temp = successor.value;
		this.delete(temp);
		node.value = temp;
	}
	private void deleteSingleChild(Node node) {
		if(node.getLeft() != null)
		{
			int temp = node.getLeft().value;
			this.delete(temp);
			node.value= temp;
		}
		else
		{
			int temp = node.getRight().value;
			this.delete(temp);
			node.value= temp;
		}
	}
	//case I 
	private void deleteLeafNode(Node node) {
		Node parent = node.parent;
		if(node.isLeftChild())
		{
			parent.setLeft(null);
		}
		else if(node.isRightChild())
		{
			parent.setRight(null);
		}
	}
	
}
