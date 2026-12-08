public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node head;
    private Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.getStudentId() == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student == null) {
            return false;
        }

        student.setGrade(newGrade);
        return true;
    }

    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.getStudentId() != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current.prev == null) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current.next == null) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        if (head == null) {
            System.out.println("No student records.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        Node current = head;

        while (current != null) {
            Node minimum = current;
            Node scan = current.next;

            while (scan != null) {
                if (scan.data.getGrade() < minimum.data.getGrade()) {
                    minimum = scan;
                }
                scan = scan.next;
            }

            Student temporary = current.data;
            current.data = minimum.data;
            minimum.data = temporary;
            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Node previous = current.prev;

            while (previous != null && previous.data.getGrade() > current.data.getGrade()) {
                Student temporary = previous.data;
                previous.data = current.data;
                current.data = temporary;
                current = previous;
                previous = current.prev;
            }

            current = current.next;
        }
    }
}
