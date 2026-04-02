class StudentService {
    Student[] students = new Student[100]; // fixed size
    int count = 0;

    // Insert
    void insert(int id, String name, double marks) {
        students[count++] = new Student(id, name, marks);
        System.out.println("Student added!");
    }

    // Display
    void display() {
    if (count == 0) {
        System.out.println("No students found.");
        return;
    }

    // Table Header
    System.out.println("-----------------------------------");
    System.out.printf("%-10s %-15s %-10s\n", "ID", "NAME", "MARKS");
    System.out.println("-----------------------------------");

    // Table Rows
    for (int i = 0; i < count; i++) {
        System.out.printf("%-10d %-15s %-10.2f\n",
                students[i].getStudentId(),
                students[i].getName(),
                students[i].getMarks());
    }

    System.out.println("-----------------------------------");
}

    // Delete
    void delete(int id) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].getStudentId() == id) {
                // shift elements left
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                count--;
                found = true;
                System.out.println("Student deleted!");
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Update
    void update(int id, String newName, double newMarks) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].getStudentId() == id) {
                students[i].setName(newName);
                students[i].setMarks(newMarks);
                found = true;
                System.out.println("Student updated!");
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Search
    void search(int id) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].getStudentId() == id) {
                System.out.println("Found -> ID: " + students[i].getStudentId() +
                        ", Name: " + students[i].getName() +
                        ", Marks: " + students[i].getMarks());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }
}