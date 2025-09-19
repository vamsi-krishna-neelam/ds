public class Main {
    public static void main(String[] args) {
        // Stack usage
        StackArray stack = new StackArray(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack Peek: " + stack.peek());   // 30
        System.out.println("Popped: " + stack.pop());        // 30
        System.out.println("Stack Peek after pop: " + stack.peek()); // 20

        // Custom ArrayList usage
        ArrayList myList = new ArrayList(5);
        myList.add(100);
        myList.add(200);
        myList.add(300);

        System.out.print("ArrayList Elements: ");
        myList.printList();  // 100 200 300

        myList.remove(1); // removing element at index 1
        System.out.print("After removing index 1: ");
        myList.printList();  // 100 300
    }
}
