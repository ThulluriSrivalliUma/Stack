import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Stack stack=new Stack();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements to be pushed into stack: ");
        int n= sc.nextInt();
        for (int i=0;i<n;i++) {
            System.out.println("Enter the element that should be pushed into the stack: ");
            stack.push(sc.nextInt());
        }
        stack.display();
        stack.peek();
        while (!stack.isEmpty()){
            stack.pop();
        }
        stack.peek();
    }
}
