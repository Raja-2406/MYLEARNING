package hashtable;

public class Main {
	
	private class HashTable{
		private HashNode []buckets;
		private int numOfBuckets;
		private int size;
		
		public HashTable() {
			this(10);
		}
		public HashTable(int capacity) {
			this.numOfBuckets=capacity;
			this.buckets=new HashNode[capacity];
			this.size=0;
		}
		
		private class HashNode{
			private Integer key;
			private String value;
			private HashNode next;
			public HashNode(Integer id ,String value) {
				this.key=id;
				this.value=value;
			}
		}
		
		public int size() {
			return size;
		}
		
		public boolean isEmpty() {
			return size ==0;
		}
		
		public int getBucketIndex(Integer key) {
			return key% numOfBuckets;
		}
	
		public void put(Integer id,String value) {
			int bucketIndex=getBucketIndex(id);
			
			size++;
		}
		public String get(Integer id) {
			return null;
		}
		public String remove(Integer id) {
			return null;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
