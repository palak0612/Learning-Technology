package DSA;

class Node {
    int data;
    Node next;

    Node(int data1, Node next1) {
        this.data = data1;
        this.next = next1;
    }

    Node(int data1) {
        this.data = data1;
        this.next = null;
    }
}

public class insertionAndDeletion {

    // Convert Array to Linked List
    private static Node convertArr2LL(int[] arr) {
        if (arr.length == 0) return null;

        Node head = new Node(arr[0]);
        Node mover = head;

        for (int i = 1; i < arr.length; i++) {  // start from 1 (important fix)
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }

    // Remove Head
    private static Node removeHead(Node head) {
        if (head == null) return null;
        return head.next;
    }

    // Print Linked List
    private static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    private static Node removeTail(Node head){
         if(head == null || head.next == null) return null;
         Node temp = head;
         while(temp.next.next != null){
          temp = temp.next;
         }
         temp.next = null;
         return head;
    }

    private static Node removeAnyNode(Node head, int k){
      if(head == null) return head;
      if(k == 1){
        Node temp = head;
        return head;
      }
      int cnt = 0;
      Node temp = head;
      Node prev = null;
      while(temp != null){
        cnt++;
        if(cnt == k){
          prev.next = prev.next.next;
          break;
        }
        prev = temp;
        temp = temp.next;
      }
      return head;
    }

    public static void main(String[] args) {

        int[] arr = {2,6,7,8,9,3,4,5,6};

        Node head = convertArr2LL(arr);

        System.out.println("Original Linked List:");
        printLL(head);

        head = removeHead(head);
        head = removeAnyNode(head, 4);
        printLL(head);
        System.out.println("After Removing Head:");
        printLL(head);

        head = removeTail(head);
        printLL(head);
    }
}