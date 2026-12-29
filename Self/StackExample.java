class Stack {
    private int stck[] = new int [10];
    private int tos;
    Stack() {
        tos = -1;
    }
    void push(int item) {
        if(tos == 9) {
            System.out.println("Stack is full");}
        else {
            stck[++tos] = item;}    
        }
    int pop() {
            if(tos<0) {
                System.out.println("Stack underflow");
                return 0; }
            else {
                return (stck[tos--]); } 
        }
    void display () {
        for(int i=0; i<10; i++) {
            System.out.print(stck[i] +" ");
        }
    }
}

class StackExample {
    public static void main (String args[]) {
        Stack s1 = new Stack();
        Stack s2 = new Stack();
        for(int i=0; i<10; i++) {
            s1.push(i);
            s2.push(i+1);
        }
        System.out.println("Elements in Stack1 : ");
        s1.display();
        System.out.println("Elements in Stack2 : ");
        s2.display();
    }
}
