class Node{
    int x;
    Node next;
    Node(int x){
        this.x = x;
        this.next = null;
    }
}
public class ListNode{
    public static Node DeleteFromStartingHead(Node head){
        if(head==null){
            return head;
        }
        Node temp = head;
        head = head.next;
        return head;
    }
    public static Node DeleteFromEnd(Node head){
        if(head==null) return head;
        Node prev = head;
        Node curr = head.next;
        while(curr.next!=null){
            prev = prev.next;
            curr = curr.next;
        }
        prev.next = null;
        return head;
    }
    public static Node DeleteKthElement(Node head,int index){
        if(head==null) return head;
        Node prev = head;
        Node temp = head.next;
        for(int i = 0;i<index-1;i++){
            temp = temp.next;
            prev = prev.next;
        }
        prev.next = temp.next;
        return head;
    }
    public static Node InsertAtTheKthPosistion(Node head,int index,int value){
        if(head==null)return head;
        Node newNode = new Node(value);
        Node temp = head;
        Node curr = head.next;

        for(int i =0;i<index-1;i++){
            temp = temp.next;
            curr = curr.next;
        }
        temp.next=newNode;
        newNode.next=curr;
        return head;
    }
    public static Node DeleteElementWithValueX(Node head,int x){
        if(head==null) return head;
        if(head.x==x){
            head = head.next;
            return head;
        }
        Node temp = head;
        while(temp.next!=null){
            if(temp.next.x==x){
                temp.next = temp.next.next;
                return head;
            }
            temp = temp.next;
        }
        return head;
    }
    public static Node InsertAtTheBeggining(Node head,int value){
       Node newnode = new Node(value);
       newnode.next = head;
       head = newnode;
       return head;
        
    }
    public static Node InsertAtTheEnd(Node head,int value){
       Node newnode = new Node(value);
       Node temp = head;
       while(temp.next!=null){
        temp = temp.next;
       }
        temp.next = newnode;
        newnode.next = null;
        return head;
    }
    public static Node addElement(Node head,int value){
        Node newNode = new Node(value);
        if(head==null){
            return  newNode;
        }
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next=newNode;
        return head;
    }
    public static Node convertArrayToLL(int[] arr) {

    if (arr == null || arr.length == 0) {
        return null;
    }
    Node head = new Node(arr[0]);

    Node temp = head;

    for (int i = 1; i < arr.length; i++) {

        Node newNode = new Node(arr[i]);
        temp.next = newNode;
        temp = newNode;
    }
    return head;
}
    public static void PrintList(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.x+" -> ");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public static int LengthLL(Node head){
        Node temp = head;
        int count = 0;
        while(temp.next!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    public static boolean Search(Node head,int value){
        Node temp = head;
        int len = LengthLL(head);
        Node newNode = new Node(value);
        for(int i = 0;i<len;i++){
            if(temp.x==newNode.x){
                return true;
            }
            temp = temp.next;
        }
        return  false;
    }
    public static Node AddTwoNumbers(Node l1,Node l2){
        Node dummy = new Node(0);
        Node temp = dummy;
        int carry = 0;
        while(l1!=null||l2!=null||carry==1){
            int sum=0;
            if(l1!=null){
                sum+=l1.x;
                l1 = l1.next;
            }
            if(l2!=null){
                sum+=l2.x;
                l2 = l2.next;
            }
            sum+=carry;
            carry=sum/10;
            Node Listnode = new Node(sum%10);
            temp.next = Listnode;
            temp = temp.next;
        }
        return dummy.next;
    }
    public static Node OddEvenLinkedList(Node head){
        if(head==null||head.next==null) return head;
        Node odd = head;
        Node even = head.next;
        Node EvenHead = head.next;
        while(even!=null&&even.next!=null){
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }
        odd.next = EvenHead;
        return head;
    }
    
public static Node Sort0_1_2(Node head) {
    if (head == null || head.next == null) return head;

    Node ZeroHead = new Node(-1);
    Node OneHead = new Node(-1);
    Node TwoHead = new Node(-1);

    Node zero = ZeroHead;
    Node one = OneHead;
    Node two = TwoHead;

    Node temp = head;

    while (temp != null) {
        if (temp.x == 0) {
            zero.next = temp;
            zero = temp;
        } else if (temp.x == 1) {
            one.next = temp;
            one = temp;
        } else {
            two.next = temp;
            two = temp;
        }

        temp = temp.next;
    }

    zero.next = (OneHead.next != null)
                ? OneHead.next : TwoHead.next;

    one.next = TwoHead.next;
    two.next = null;

    return ZeroHead.next;
}
public static Node RemoveNthNodeFromTheEnd(Node head,int n){
    if(head.next==null)return null;
    Node fast = head;
    for(int i = 0;i<n;i++){
        fast = fast.next;
    }
    Node slow = head;
    if(fast==null){
        return head.next;
    }
    while(fast.next!=null){
        slow = slow.next;
        fast = fast.next;
    }
    slow.next = slow.next.next;
    return head;
}
public static Node ReverseLL(Node head){
    Node temp = head;
    Node prev = null;
    while(temp!=null){
        Node front = head.next;
        front = temp.next;
        temp.next = prev;
        prev = temp;
        temp = front;
    }
    return prev;
}
public static Node Middle(Node head){
    Node slow = head;
    Node fast = head;
    while(fast!=null&&fast.next!=null){
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
public static Node DeleteMiddle(Node head){
    Node slow = head;
    Node fast = head;
    fast = fast.next.next;
    while(fast!=null&&fast.next!=null){
        slow = slow.next;
        fast = fast.next.next;
    }
    slow.next = slow.next.next;
    return head;
}
public static boolean LinkedListPalin(Node head){
    Node slow = head;
    Node fast = head;
    while(fast.next!=null&&fast.next.next!=null){
        slow = slow.next;
        fast = fast.next.next;
    }
    Node newHead = ReverseLL(slow.next);

    Node first = head;
    Node second = newHead;

    while(second!=null){
        if(first.x!=second.x){
            ReverseLL(newHead);
            return false;
        }
        first = first.next;
        second = second.next;
    }
    ReverseLL(newHead);
    return true;
}
public Node getIntersectionNode(Node headA,Node headB){
    Node a = headA;
    Node b = headB;

    while (a != b) {

        if (a == null) {
            a = headB;
        } else {
            a = a.next;
        }

        if (b == null) {
            b = headA;
        } else {
            b = b.next;
        }
    }

    return a;
}
public boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while(fast!=null&&fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow) return true;
        }
        return false;
    }
    public static void main(String[] args){
        Node head = null;
        head = addElement(head, 10);
        head = addElement(head, 20);
        head = addElement(head, 40);
        head = addElement(head, 50);
        // head = addElement(head, 60);
        // head = addElement(head, 80);
        PrintList(head);
        System.out.println();
        head=DeleteMiddle(head);
        PrintList(head);
        
    }
}
