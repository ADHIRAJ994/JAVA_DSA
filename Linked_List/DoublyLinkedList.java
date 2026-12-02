class Node{
    int x;
    Node next;
    Node prev;
    Node(int x){
        this.x = x;
        this.next=null;
        this.prev=null;
    }
}
public class DoublyLinkedList {
    public static Node AddElementFromLast(Node head,int value){
        Node newNode = new Node(value);
        if(head==null)return newNode ;
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        return head;
    }
    public static Node DeleteElementFromEnd(Node head){
        if(head==null)return head ;
        Node temp = head.next;
        Node previous = head;
        while(temp.next!=null){
            temp = temp.next;
            previous = previous.next;
        }
        previous.next=null;
        return head;
    }
    public static Node DeleteElementFromKthPosition(Node head,int index){
        Node temp = head.next;
        Node prev = head;
        for(int i = 0;i<index-1;i++){
            temp = temp.next;
            prev = prev.next;
        }
        prev.next = temp.next;
        temp.next.prev = prev;
        return head;
    }
    public static Node convertArraytoDLL(int []arr){
         if (arr == null || arr.length == 0) {
        return null;
        }
        Node head = new Node(arr[0]);
        Node prev = head;

        for(int i = 1;i<arr.length;i++){
            Node newNode = new Node(arr[i]);
            prev.next = newNode;
            newNode.prev = prev;

            prev=newNode;
        }
        return head;
    }
    public static void PrintList(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.x+"-> <- ");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        Node head = null;
        head = AddElementFromLast(head, 10);
        head = AddElementFromLast(head, 20);
        head = AddElementFromLast(head, 30);
        head = AddElementFromLast(head, 40);
        head = AddElementFromLast(head, 50);
        head = AddElementFromLast(head, 60);
        PrintList(head);
        System.out.println();
        // head = DeleteElementFromEnd(head);
        // head = convertArraytoDLL(arr);
        head = DeleteElementFromKthPosition(head, 4);
        PrintList(head);
    }
}
