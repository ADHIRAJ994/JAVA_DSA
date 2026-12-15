import java.util.HashMap;

class Node{
    int x;
    Node next;
    Node random;
    Node(int x){
        this.x = x;
        this.next = null;
        this.random=null;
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
    Node fast = head.next;// To find the second middle element if the LL is Even if odd then keep fast=head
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
public static Node DetectFirstNodeOfCycle(Node head){
    Node slow = head;
        Node fast = head;
        while(fast!=null&&fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow){
                slow = head;
                while(slow!=fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
}
public static Node findKNode(Node temp,int k){
    k-=1;
    while(temp!=null&&k>0){
        k--;
        temp = temp.next;
    }
    return temp;
}
public static Node detectKthNode(Node head,int k){
    Node temp = head;
    Node nextNode = head;
    Node prevNode = null;
    while(temp!=null){
        Node KNode = findKNode(temp,k);
        if(KNode==null){
            if(prevNode!=null){
                prevNode.next = temp;
                break;
            }
        }
        nextNode = KNode.next;
        KNode.next = null;
        ReverseLL(temp);
        if(temp==head){
            head = KNode;
        }else{
            prevNode.next = KNode;
        }
        prevNode = temp;
        temp = nextNode;
    }
    return head;
}
public static Node findNthNode(Node head,int k){
    int cnt = 1;
    while(head!=null){
        if(cnt==k)return head;
        cnt++;
        head = head.next;
    }
    return  head;
}
public static Node rotateRightKthTimes(Node head,int k){
    if(head==null||k==0)return head;
    int len = 1;
    Node tail = head;
    while(tail.next!=null){
        len++;tail=tail.next;
    }
    if(k%len==0)return head;
    k=k%len;
    tail.next = head;
    Node NewLastNode = findNthNode(head,len-k);
    head = NewLastNode.next;
    NewLastNode.next = null;
    return head;
}
public static Node mergeTwoLists(Node l1,Node l2){
    if(l1==null) return l2;
    if(l2==null) return l1;
    if(l1.x>l2.x){
        Node temp = l1;
        l1=l2;
        l2 = temp;
    }
    Node res = l1;
    while(l1!=null&&l2!=null){
        Node temp = null;
        while(l1!=null&&l1.x<=l2.x){
            temp = l1;
            l1 = l1.next;
        }
        temp.next = l2;
        Node tep = l1;
        l1=l2;
        l2=tep;
    }
    return res;
}
public static Node merge(Node list1, Node list2) {

    Node dummyNode = new Node(-1);
    Node res = dummyNode;

    while (list1 != null && list2 != null) {

        if (list1.x <= list2.x) {
            res.next = list1;
            res = list1;
            list1 = list1.next;
        }
        else {
            res.next = list2;
            res = list2;
            list2 = list2.next;
        }
    }

    if (list1 != null) {
        res.next = list1;
    }
    else {
        res.next = list2;
    }

    return dummyNode.next;
}
public static Node sortList(Node head){
    if(head==null||head.next==null){
        return head;
    }
    Node middle = Middle(head);

    Node rightHead = middle.next;
    middle.next = null;

    Node left = sortList(head);
    Node right = sortList(rightHead);

    return merge(left, right);

}
public static Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        HashMap<Node, Node> map = new HashMap<>();

        // Step 1: Create copies of all nodes
        Node temp = head;

        while (temp != null) {
            Node copy = new Node(temp.x);
            map.put(temp, copy);
            temp = temp.next;
        }

        // Step 2: Connect next and random pointers
        temp = head;

        while (temp != null) {

            Node copy = map.get(temp);

            copy.next = map.get(temp.next);
            copy.random = map.get(temp.random);

            temp = temp.next;
        }

        return map.get(head);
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
