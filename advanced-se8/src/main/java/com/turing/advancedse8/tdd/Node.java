package com.turing.advancedse8.tdd;

public class Node {
	int value;
	Node left,right,parent;
	public Node getParent() {
		return parent;
	}
	public void setParent(Node parent) {
		this.parent = parent;
	}
	Node(int value)
	{
		this.value = value;
	}
	public int getValue() {
		return value;
	}
	public void setValue(int value) {
		this.value = value;
	}
	public Node getLeft() {
		return left;
	}
	public void setLeft(Node left) {
		this.left = left;
	}
	public Node getRight() {
		return right;
	}
	public void setRight(Node right) {
		this.right = right;
	}
	public boolean isLeaf()
	{
		return this.left == null && this.right == null;
	}
	public boolean isLeftChild()
	{
		return this.parent!=null && this.parent.getLeft()==this;
	}
	public boolean isRightChild()
	{
		return this.parent!=null && this.parent.getRight()==this;
	}
	public boolean haveSingleChild()
	{
		return (this.left == null && (this.right!=null && this.right.isLeaf()))
				||((this.left != null && this.left.isLeaf()) && this.right==null);
	}
}
