package com.leetcode.category.sort;

/**
 * Problem: 148. Sort List
 * URL: https://leetcode.com/problems/sort-list/
 * Difficulty: Medium
 * Pattern: Sort
 */
public class SortList {
    private class ListNode {
      public ListNode next;
      public int val;

      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public static void main(String[] args) {
        SortList sol = new SortList();
        // Test cases here
    }


    public void solve() {
    }

    public ListNode sortList(ListNode head) {

      if (head == null || head.next == null) {
        return head;
      }

      // find median of the list
      ListNode fast = head, slow = head;
      while(fast != null && fast.next != null) {
        fast = fast.next.next;
        slow = slow.next;
      }

      ListNode h1 = head;
      ListNode h2 = slow.next;
      slow.next = null;

      h1 = sortList(head);
      h2 = sortList(h2);

      return merge(h1, h2);
    }

    private ListNode merge(ListNode h1, ListNode h2) {
      ListNode dummy = new ListNode(0);
      ListNode p = dummy;

      while(h1 != null || h2 != null) {
        if (h1.val <= h2.val) {
          p.next = h1;
          h1 = h1.next;
        } else {
          p.next = h2;
          h2 = h2.next;
        }

        p = p.next;
      }

      while (h1 != null) {
        p.next = h1;
      }

      while (h2 != null) {
        p.next = h2;
      }

      return dummy.next;
    }


    
}
