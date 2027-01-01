package tree;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
public class BinaryTree {
	private TreeNode root;
		private class TreeNode{
		private TreeNode left;
		private TreeNode right;
		private int data;
		public TreeNode(int data) {
			this.data=data;
		}
	}	
	public void createBinaryTree() {
		TreeNode first = new TreeNode(1);
		TreeNode second = new TreeNode(2);
		TreeNode thrid= new TreeNode(3);
		TreeNode fourth = new TreeNode(4);
		TreeNode fifth= new TreeNode(5);
		TreeNode sixth = new TreeNode(6);
		root=first;
		first.left=second;
		first.right=thrid;
		second.left=fourth;
		second.right=fifth;
		thrid.left=sixth;
	}
	public void preOrderTraversal(TreeNode root) {
		if(root==null) { //base class
			return;
		}
		System.out.println(root.data);
		preOrderTraversal(root.left);
		preOrderTraversal(root.right);
	}
	public void preOrderUsingStack() {
		if(root==null) {
			return;
		}
		Stack<TreeNode> st=new Stack<>();
		 st.push(root);	 
		 while(!st.isEmpty()) {
			 TreeNode temp=st.pop();
			 System.out.print(temp.data);
			 if(temp.right != null) {
				 st.push(temp.right);
			 }
			 if(temp.left != null) {
				 st.push(temp.left);
			 }
		 }		
	}
	public void inorder(TreeNode root) {
		if(root==null) {
			return;
		}
		inorder(root.left);
		System.out.print(root.data);
		inorder(root.right);
	}	
	public void inorderUsingStack(TreeNode root) {
		if(root==null) {
			return;
		}
		Stack<TreeNode> st=new Stack<>();
		TreeNode temp=root;
		while(!st.isEmpty()||temp!=null) {
			if(temp!=null) {				
				st.push(temp);
				temp=temp.left;
		}else {
			temp=st.pop();
			System.out.print(temp.data);
			temp=temp.right;
		}
			}
		}
	public void postOrder(TreeNode root) {
		if(root==null) {
			return;
		}
		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.data+" ");
	}
	public void postOrderUsingStack(TreeNode root) {
		TreeNode current=root;
		Stack<TreeNode> st=new Stack <>();
		while(current !=null ||!st.isEmpty()) {
			if(current!=null) {
			st.push(current);
			current=current.left;
		}else {
			TreeNode temp=st.peek().right;
			if(temp==null) {
				temp= st.pop();
				System.out.println(temp.data +" ");
				while(!st.isEmpty()&& temp==st.peek().right) {
					temp=st.pop();
					System.out.println(temp.data +" ");
				}
			}
			else {
				current=temp;
			}
		}
		}
		}
	public void levelOrder(TreeNode root) {	
		if(root ==null) {
			return;
		}
		Queue<TreeNode> q=new LinkedList<>();
		
		q.offer(root);
		
		while(!q.isEmpty()) {
			TreeNode temp=q.poll();
			
			System.out.println(temp.data+" ");
		
		if(temp.left !=null) {
			q.offer(temp.left);
		}if(temp.right !=null) {
			q.offer(temp.right);
		}
		
	}
		}
	
	public int findMax(TreeNode root) {
		if(root ==null) {
			return Integer.MIN_VALUE;
		}int result=root.data;
		int left=findMax(root.left);
		int right=findMax(root.right);
		if(result<left) {
			result=left;
		}if(result <right) {
			result=right;
		}
		return result;
	}
	
	public int findMaxUsingLevelOrder(TreeNode root) {
		int result=root.data;
		Queue<TreeNode> q=new LinkedList<>();
		q.offer(root);
		while(!q.isEmpty()) {
			TreeNode temp=q.poll();
			if(temp.data>result) {
				result=temp.data;
			}
			if(temp.left!=null) {
				q.offer(temp.left);
			}if(temp.right!=null) {
				q.offer(temp.right);
			}
		}
		return result;
	}
	public static void main(String[] args) {
		BinaryTree bt=new BinaryTree();
		bt.createBinaryTree();
	//	bt.preOrderTraversal(bt.root);
		//bt.preOrderUsingStack();
	//	bt.inorder(bt.root);
	//	bt.inorderUsingStack(bt.root);	
		//bt.postOrder(bt.root);
		//bt.postOrderUsingStack(bt.root);
		bt.levelOrder(bt.root);
		System.out.println(bt.findMaxUsingLevelOrder(bt.root));
	}
}
