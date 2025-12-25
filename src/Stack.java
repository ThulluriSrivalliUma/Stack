public class Stack {
    Node top=null;
    public void push(int data) {
        Node newNode=new Node(data);
        newNode.next=top;
        top=newNode;
        System.out.println(data+" Pushed to stack");
    }

    public void display() {
        Node temp=top;
        System.out.print("Stack: ");
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public boolean isEmpty() {
        return top==null;
    }
}