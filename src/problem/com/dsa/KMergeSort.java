package problem.com.dsa;
class ListNode{
	int val;
	ListNode next;
	ListNode(){}
	ListNode(int val){
		this.val=val;
	}
	ListNode(int val, ListNode next){
		this.val=val;
		this.next=next;
	}
	@Override
	public String toString() {
		return "ListNode [val=" + val + ", next=" + next + "]";
	}
	
}

public class KMergeSort {

	public static void main(String[] args) {
		/*
		 * Input: lists = [[1,4,5],[1,3,4],[2,6]]
		 *  Output: [1,1,2,3,4,4,5,6]
		 */
		ListNode [] lists = new ListNode [3];
		lists[0] = new ListNode(1);
		lists[0].next = new ListNode(4);
		lists[0].next.next = new ListNode(5);
		
		lists[1] = new ListNode(1);
		lists[1].next = new ListNode(3);
		lists[1].next.next = new ListNode(4);
		
		lists[2] = new ListNode(2);
		lists[2].next = new ListNode(6);
	
		
		ListNode result = mergList(lists);
		while (result != null) {
			System.out.print(result.val);
			if (result.next != null) {
				System.out.print("->");
			}
			result = result.next;
		}
	}

	private static ListNode mergList(ListNode [] lists) {
		if(lists==null || lists.length==0) {
			return null;
		}
		int n = lists.length;
		return divider(lists,0,n-1);
		}

	private static ListNode divider(ListNode[] lists, int s, int e) {
		if(s==e) {
			return lists[s];
		}
		int mid = s+(e-s)/2;
		ListNode left = divider(lists,s,mid);
		ListNode right = divider(lists,mid+1,e);
		return merge(left,right);
	}

	private static ListNode merge(ListNode left, ListNode right) {
		if(left==null) {
			return right;
		}
		if(right==null) {
			return left;
		}
		if(left.val<right.val) {
			left.next = merge(left.next,right);
			return left;
		}else {
			right.next = merge(left,right.next);
			return right;
		}
	}
}
