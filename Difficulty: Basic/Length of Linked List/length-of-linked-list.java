/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int a){
        data = a;
        next = null;
    }
}
*/
class Solution {
    public int getCount(Node head) {
        // code here
        
        int len=0;
        Node x=head;
        
        while(x!=null){
           
           x=x.next;
           len++;
       }
       return len;
        
    }
}