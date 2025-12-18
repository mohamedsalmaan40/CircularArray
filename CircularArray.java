import java.util.Scanner;

public class CircularArray {

    int[] arr;
    int size;
    int front = -1, rear = -1;

    // Constructor to set array size
    CircularArray(int size) {
        this.size = size;
        arr = new int[size];
    }

    // Check if array is full
    boolean isFull() {
        return (front == 0 && rear == size - 1) || (rear + 1 == front);
    }

    // Check if array is empty
    boolean isEmpty() {
        return front == -1;
    }

    // Check duplicate element
    boolean isDuplicate(int value) {
        if (isEmpty()) return false;

        int i = front;
        while (true) {
            if (arr[i] == value) {
                return true;
            }
            if (i == rear) break;
            i = (i + 1) % size;
        }
        return false;
    }

    // Add element
    void add(int value) {
        if (isFull()) {
            System.out.println("Array is full");
            return;
        }

        if (isDuplicate(value)) {
            System.out.println("Duplicate element not allowed");
            return;
        }

        if (front == -1) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % size;
        }
        arr[rear] = value;
        System.out.println("Element added");
    }

    // Remove element
    void remove() {
        if (isEmpty()) {
            System.out.println("Array is empty");
            return;
        }

        System.out.println("Removed element: " + arr[front]);

        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    // Display elements
    void display() {
        if (isEmpty()) {
            System.out.println("Array is empty");
            return;
        }

        System.out.print("Circular Array: ");
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println();
    }

    // Search element
    void search(int value) {
        if (isEmpty()) {
            System.out.println("Array is empty");
            return;
        }

        int i = front;
        while (true) {
            if (arr[i] == value) {
                System.out.println("Element found");
                return;
            }
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println("Element not found");
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        CircularArray ca = new CircularArray(size);

        int choice;
        do {
            System.out.println("\n1. Add");
            System.out.println("2. Remove");
            System.out.println("3. Display");
            System.out.println("4. Search");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    ca.add(sc.nextInt());
                    break;
                case 2:
                    ca.remove();
                    break;
                case 3:
                    ca.display();
                    break;
                case 4:
                    System.out.print("Enter value to search: ");
                    ca.search(sc.nextInt());
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);

        sc.close();
    }
}
