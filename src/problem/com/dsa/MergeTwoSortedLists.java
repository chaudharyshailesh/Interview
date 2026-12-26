package problem.com.dsa;

public class MergeTwoSortedLists {
	/*
	 * Input: list1 = [1,2,4], list2 = [1,3,4] 
	 * Output: [1,1,2,3,4,4]
	 */

	public static void main(String[] args) {
		
		ListNode list1 = new ListNode(1);
		list1.next = new ListNode(2);
		list1.next.next = new ListNode(4);
		ListNode list2 = new ListNode(1);
		list2.next = new ListNode(3);
		list2.next.next = new ListNode(4);
		/* 1->1->2->3->4->4 */
		
	   ListNode list = mergSort(list1, list2);
	   while (list != null) {
		   System.out.print(list.val);
		   if(list.next != null) {
			   System.out.print("->");
		   }
		   list = list.next;
	   }
	}

	private static ListNode mergeSort(ListNode list1, ListNode list2) {
		ListNode dummy = new ListNode(-1);
		ListNode current = dummy;
		while(list1 != null && list2 != null) {
			if(list1.val<list2.val) {
				current.next = list1;
				list1 = list1.next;
			}else {
				current.next = list2;
				list2 = list2.next;
			}
			current = current.next;
		}
		if(list1 != null) {
			current.next = list1;
		}else {
			current.next = list2;
		}

		return dummy.next;
	}
 private static ListNode mergSort(ListNode list1, ListNode list2) {
	 if(list1 == null) {
		 return list2;
	 }
	 if(list2 == null) {
	return list1;
	 }
	 if(list1.val<list2.val) {
		list1.next =  mergSort(list1.next,list2);
		return list1;
	 }else {
		 list2.next = mergSort(list1,list2.next);
		 return list2;
	 }
	 
 }

}
