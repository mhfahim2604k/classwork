package Class_Task;

class Stack {
    int[] stck = new int[10]; // 10 elements array
    int tos; // top of stack
    // Constructor
    Stack() {
        tos = -1; // empty stack
    }
    // Push method
    void push(int item) {
        if (tos == 9) {
            System.out.println("Stack is full.");
        } else {
            tos++;
            stck[tos] = item;
        }
    }
    // Pop method
    int pop() {
        if (tos < 0) {
            System.out.println("Stack underflow.");
            return 0;
        } else {
            int item = stck[tos];
            tos--;
            return item;
        }
    }
}
public class stackdsa {
    public static void main(String[] args) {
        Stack myStack = new Stack();
// Push elements
        for (int i = 10; i < 20; i++) {
            myStack.push(i);
        }
// Attempt to push one more
        myStack.push(20);
        System.out.println("Popping:");
// Pop elements
        for (int i = 0; i < 10; i++) {
            System.out.println(myStack.pop());
        }
// Attempt to pop from empty stack
        myStack.pop();
    }
}
