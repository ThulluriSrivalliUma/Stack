public class Stack {
    Node top=null;
    public void push(int data) {
        Node newNode=new Node(data);
        newNode.next=top;
        top=newNode;
        System.out.println(data+" Pushed to stack");
    }
    public void peek() {
        if (top==null) {
            System.out.println("Stack is empty.");
        } else{
            System.out.println("Top element is: "+top.data);
        }
    }
    public void pop() {
        if (top==null){
            System.out.println("Stack is empty, cannot pop any element.");
        } else {
            System.out.println(top.data+" popped from stack");
            top=top.next;
        }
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