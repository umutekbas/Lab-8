public class Main {

    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student ali = new Student(24444001, "Ali", 0);
        Student ayse = new Student(24444002, "Ayse", 0);
        Student mehmet = new Student(24444003, "Mehmet", 0);
        Student zeynep = new Student(24444004, "Zeynep", 0);
        Student can = new Student(24444005, "Can", 0);

        studentList.insertEnd(ali);
        studentList.insertEnd(ayse);
        studentList.insertEnd(mehmet);
        studentList.insertEnd(zeynep);
        studentList.insertEnd(can);

        waitingQueue.enqueue(ali);
        waitingQueue.enqueue(ayse);
        waitingQueue.enqueue(mehmet);
        waitingQueue.enqueue(zeynep);
        waitingQueue.enqueue(can);

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");
        gradeNextStudent(waitingQueue, studentList, 80);
        gradeNextStudent(waitingQueue, studentList, 95);
        gradeNextStudent(waitingQueue, studentList, 65);

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 not found.");
        }

        studentList.displayForward();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }

    private static void gradeNextStudent(
            StudentQueue waitingQueue, StudentDoublyList studentList, int grade) {
        Student student = waitingQueue.dequeue();

        if (student != null) {
            studentList.updateGrade(student.getStudentId(), grade);
            System.out.println(student.getName() + " graded: " + student.getGrade());
        }
    }
}
