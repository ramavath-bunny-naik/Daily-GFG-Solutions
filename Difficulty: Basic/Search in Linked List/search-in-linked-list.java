/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public boolean searchKey(Node head, int key) {
        // Code here
        Node x=head;
        
        while(x!=null){
            // x=x.next;
            if(x.data==key){
            return true;
            }
             x=x.next;
        }
        
        
        return false;
        
    }
}