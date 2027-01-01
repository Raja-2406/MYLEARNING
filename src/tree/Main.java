package tree;
import java.util.*;
public class Main {
	private TreeNode root;
	private class TreeNode{
		private TreeNode left;
		private TreeNode right;
		private int data;
		public TreeNode(int data) {
			this.data=data;
		}
		
	}
	
	public void insert(int value) {
		root=insertIntoFunction(root,value);
		
	}
	public TreeNode insertIntoFunction(TreeNode root,int value) {
		if(root ==null) {
			return root=new TreeNode(value);
		}
		if(value<root.data) {
			root.left= insertIntoFunction(root.left,value);
		}else {
			root.right=insertIntoFunction(root.right,value);
		}
		return root;
	}
	public TreeNode buildTree(int [] arr) {
		if(arr==null || arr.length ==0) {
			return null;
		}
		TreeNode root=new TreeNode(arr[0]);
		Queue<TreeNode> q= new LinkedList<>();
		q.offer(root);
		int i=1;
		while(!q.isEmpty() && i< arr.length) {
			TreeNode current= q.poll();
			if(i < arr.length && arr[i] != -1) {
				current.left =new TreeNode(arr[i]);
				q.offer(current.left);
				
			}i++;
			if(i< arr.length && arr[i] != -1) {
				current.right=new TreeNode(arr[i]);
				q.offer(current.right);
			}i++;
			
		}
		
		
		return root;
		
	}
	public void print(TreeNode root) {
		if(root==null) {
			return;
		}
		print(root.left);
		System.out.print(root.data);
		print(root.right);
	}
	
	public void printTreeSideways(TreeNode root, int space) {
		// Base case
		if (root == null) {
			return;
		}

		// Increase the distance between levels
		int spacingCount = 5;
		space += spacingCount;

		// 1. Process the right child first (it will print at the top)
		printTreeSideways(root.right, space);

		// 2. Print the current node after padding with spaces
		System.out.println();
		for (int i = spacingCount; i < space; i++) {
			System.out.print(" ");
		}
		System.out.print(root.data + "\n");

		// 3. Process the left child (it will print at the bottom)
		printTreeSideways(root.left, space);
	}
	
	public static void main(String[] args) {
		Main t=new Main();
		Scanner get=new Scanner(System.in);
		int [] arr = {20,8,22,5,3,25};
		TreeNode tree=t.buildTree(arr);
		
		t.printTreeSideways(tree,0);

//		t.insert(10);
//		t.insert(20);
//		t.insert(0);
//		t.insert(4);
//		t.insert(50);
//		t.insert(60);
//		
//		t.printTreeSideways(t.root, 0);
		
	}

}
