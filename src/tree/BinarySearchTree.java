package tree;
import java.util.*;

public class BinarySearchTree {
	private TreeNode root;
	
	private class TreeNode{
		private int data;
		private TreeNode left;
		private TreeNode right;
		
		public TreeNode(int data) {
			this.data=data;
			
		}}
		
		public void insert(int value) {
			root=insertIntoFunction(root,value);
		}
		
		

		public TreeNode insertIntoFunction(TreeNode root,int value) {
			if(root ==null ) {
				root =new TreeNode(value);
				return root;
			}
			if(value<root.data) {
				root.left=insertIntoFunction(root.left,value);
			}
			else {
				root.right=insertIntoFunction(root.right,value);
			}
				return root;
			}
		
		public void display(TreeNode root) {
			if (root ==null) {
				return;
			}
			Queue<TreeNode> q=new LinkedList<>();
			q.offer(root);
			while(!q.isEmpty()) {
				TreeNode temp=q.poll();
				System.out.print(temp.data);
				if(temp.left!=null) {
					q.offer(temp.left);
				}
				if(temp.right!=null) {
					q.offer(temp.right);
				}
				
				
			}
		}
		public TreeNode search(TreeNode root,int value) {
			if(root==null||root.data==value) {
				return root;
			}
			if(value<root.data) {
				return search(root.left,value);
			}else {
				return search(root.right,value);
			}
		}
		
		
		public boolean isvalid(TreeNode root) {
			if(root==null) {
				
				return true;
			}
			Stack<TreeNode> st=new Stack<>();
			TreeNode temp=root;
			int previous=root.data;
			while(!st.isEmpty()||temp!=null) {
				while(temp!=null) {
					st.push(temp);
					temp=temp.left;
				}
				
				temp=st.pop();
				if(previous>=temp.data) {
					return false;
				}
				previous=temp.data;
				temp=temp.right;
			}
			return true;
		}
		
		public boolean isValid(TreeNode root,long min,long max) {
			if(root==null) {
				return true;
			}
			if(root.data<=min||root.data>=max) {
				return false;
			}
			
			return isValid(root.left,min,root.data) && isValid(root.right,root.data,max);
		}
			
		
	public static void main(String[] args) {
		BinarySearchTree bst=new BinarySearchTree();
		bst.insert(10);
		bst.insert(20);
		bst.insert(30);
		bst.insert(45);
		bst.insert(4);
		bst.insert(5);
		bst.insert(3);
		
		TreeNode result = bst.search(bst.root, 3);
		if (result != null) {
		    System.out.println("Found: " + result.data);
		} else {
		    System.out.println("Value not found.");
		}
		
		
		// TODO Auto-generated method stub

	}

}
