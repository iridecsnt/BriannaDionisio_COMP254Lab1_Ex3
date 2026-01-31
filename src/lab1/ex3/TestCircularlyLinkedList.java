package lab1.ex3;

public class TestCircularlyLinkedList {

    public static void main(String[] args) {
        CircularlyLinkedList<Integer> list = new CircularlyLinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        CircularlyLinkedList<Integer> copy = list.clone();

        System.out.println("Original: " + list);
        System.out.println("Clone:    " + copy);

        list.removeFirst();
        System.out.println("After removing from original:");
        System.out.println("Original: " + list);
        System.out.println("Clone:    " + copy);
    }
}
