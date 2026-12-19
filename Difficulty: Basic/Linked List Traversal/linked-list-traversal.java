/* Structure for Linked List node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> printList(Node head) {
        // code here
        ArrayList<Integer> a=new ArrayList<>();
        Node x=head;
        while(x!=null){
            a.add(x.data);
            x=x.next;
        }
        return a;
        
        
    }
}