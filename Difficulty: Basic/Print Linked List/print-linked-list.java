/*
class Node {
    int data;
    Node next;

    Node(int val) {
        data = val;
        next = null;
    }
}
*/

class Solution {
    void printList(Node head) {
        // code here
        Node x=head;
        while(x.next!=null){
            System.out.print(x.data+" ");
            x=x.next;
            
        }
        System.out.print(x.data);
        
    }
}