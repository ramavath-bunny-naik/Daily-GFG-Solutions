/* Linked List Node Structure
class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = next;
    }
}
*/

class Solution {
    public Node removeLastNode(Node head) {
        // code here
        if(head.next==null){
            head=null;
            return head;
        }
        Node x=head;
        while(x.next.next!=null){
            x=x.next;
        }
        x.next=null;
        return head;
    }
}