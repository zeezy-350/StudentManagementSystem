import java.util.*;
public class Main {
    public  static void main(String[] args){
        /*Student don = new Student("Don", 6769, 1.9);
        don.setStudentId(6167);
        don.setGpa(1.8);
        System.out.println(don);
        Student nate = new Student("Nate", 1106, 3.3);
        Student dave = new Student("Dave", 2943, 2.6);
        Student vegeta = new Student("Vegeta", 2947, 0.1);

        StudentManager manager = new StudentManager();
        manager.addStudent(nate);
        manager.addStudent(don);
        manager.addStudent(dave);
        manager.addStudent(vegeta);
        manager.displayAllStudents();
        System.out.println(manager.calculateAverageGpa());
        System.out.println(manager.findStudentWithHighestGpa());
        System.out.println(manager.findStudent(2943));
        manager.removeStudent(6167);
        System.out.println("");
        manager.displayAllStudents();
        System.out.println();*/
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        int option = 8;
        while(option != 0) {
            System.out.println("===== STUDENT MANAGEMENT SYSTEM =====\n" +
                    "\n" +
                    "1. Add Student\n" +
                    "2. Remove Student\n" +
                    "3. Find Student\n" +
                    "4. Display All Students\n" +
                    "5. Calculate Average GPA\n" +
                    "6. Find Student With Highest GPA\n" +
                    "7. Update Student\n" +
                    "8. Order by GPA highest to lowest\n" +
                    "9. Display students in alphabetical order\n" +
                    "0. Exit\n" +
                    "\n" +
                    "Enter your choice:");
            if (scanner.hasNextInt()) {
                // Read integer
                option = scanner.nextInt();
            } else {
                // Print error message
                System.out.println("Not an integer");
                scanner.next();
                continue;
                // Consume invalid input
            }
            scanner.nextLine();
            switch (option) {
                case 1:
                    //add student
                    System.out.println("Pick a name");
                    String name = scanner.nextLine();
                    System.out.println("Enter Student ID");
                    int id;
                    while (!scanner.hasNextInt()) {
                        // Display an error message
                        // Consume the invalid input
                        System.out.println("Not an integer");
                        System.out.println("Enter Student ID");
                        scanner.next();
                    }
                    // Read and store the student ID
                    id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Pick a GPA");
                    double gpa;
                    while (!scanner.hasNextDouble()) {
                        System.out.println("Not a valid GPA");
                        System.out.println("Enter GPA");
                        scanner.next();
                    }
                    gpa = scanner.nextDouble();
                    while(gpa > 4.0 || gpa < 0.0){
                        System.out.println("Not a valid GPA");
                        System.out.println("Enter GPA");
                        while (!scanner.hasNextDouble()) {
                            System.out.println("Not a valid number");
                            scanner.next();
                        }
                        gpa = scanner.nextDouble();
                    }
                    Student created = new Student(name, id, gpa);
                    if (manager.addStudent(created)) {
                        System.out.println("Student created");
                    } else {
                        System.out.println("A student with that ID already exists");
                    }
                    break;

                case 2:
                    // Remove student
                    System.out.println("Enter a student id");
                    while (!scanner.hasNextInt()) {
                        // Display an error message
                        // Consume the invalid input
                        System.out.println("Not an integer");
                        System.out.println("Enter Student ID");
                        scanner.next();
                    }
                    int id1 = scanner.nextInt();
                    if (manager.removeStudent(id1)) {
                        System.out.println("Student removed");
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    // Find student
                    System.out.println("Enter a student id");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Not an integer");
                        System.out.println("Enter Student ID");
                        scanner.next();
                    }
                    int id2 = scanner.nextInt();
                    Student result = manager.findStudent(id2);
                    if(result == null){
                        System.out.println("Student not found");
                    }else{
                        System.out.println(result);
                    }
                    break;

                case 4:
                    manager.displayAllStudents();
                    break;

                case 5:
                    //calculate gpa
                    System.out.printf("Average GPA: %.2f%n", manager.calculateAverageGpa());
                    break;
                case 6:
                    //return highest gpa
                    Student highest = manager.findStudentWithHighestGpa();
                    if(highest == null){
                        System.out.println("No student found");
                    }else{
                        System.out.println(highest);
                    }
                    break;

                case 7:
                    //update student
                    System.out.println("Enter a student id");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Not an integer");
                        System.out.println("Enter Student ID");
                        scanner.next();
                    }
                    int id3 = scanner.nextInt();
                    scanner.nextLine();
                    Student result1 = manager.findStudent(id3);
                    if(result1 == null){
                        System.out.println("Student not found");
                        break;
                    }else {
                        System.out.println("Enter new name");
                    }
                    String newName = scanner.nextLine();
                        System.out.println("Enter new gpa");
                        while (!scanner.hasNextDouble()) {
                            System.out.println("Not a valid number");
                            System.out.println("Enter gpa");
                            scanner.next();
                        }
                        double newGpa = scanner.nextDouble();
                        while(newGpa > 4.0 || newGpa < 0.0) {
                            System.out.println("Not a valid GPA");
                            System.out.println("Enter GPA");
                                if(scanner.hasNextDouble()){
                                newGpa = scanner.nextDouble();
                                }else{
                                    scanner.next();
                                }
                        }
                        if (manager.updateStudent(id3, newName, newGpa)) {
                            System.out.println("Student updated");
                        }else{
                            System.out.println("Student not updated");
                        }

                        break;

                case 8:
                    //order by gpa in descending order
                    manager.displayStudentsByGpa();
                    break;

                case 9:
                    //order alphabetically
                    manager.displayStudentsByName();
                    break;


                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }


    }
}
