// Last updated: 21/12/2026, 14:09:27
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        if(head == null) return  0;

        if(head.next == null ) return  head.val;
        if(head.next != null && head.next.next == null ) return head.val+head.next.val;

        int n=0;
        ListNode temp = head;

        while(temp.next != null){
            temp = temp.next;
            n++;
        }
        n++;
        int [] arr = new int[n];
        int i =0;
        while(head.next != null){

            arr[i] = head.val;
            head = head.next;
            i++;
        }

        arr[i] = head.val;

        int max = 0;
        for(int j=0;j<n/2;j++){
            //System.out.println(max+ " " + arr[j] + " " + arr[n-1-j] + " " + j + " " + n);
            if(max < (arr[j]+ arr[n-1-j]))
                max = arr[j] + arr[n-1-j];
        }

       return max;

    }
}