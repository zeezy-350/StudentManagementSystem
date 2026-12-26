import java.util.*;


public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager(){
        students = new ArrayList<>();
    }

    public boolean addStudent(Student student){
        if(findStudent(student.getStudentId()) == null){
            students.add(student);
            return true;
        }
        return false;
    }

    public boolean removeStudent(int id) {
        if (!students.isEmpty()) {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == id) {
                    students.remove(i);
                    return true;
                }
            }
        }
        return false;
    }

    public Student findStudent(int id) {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).getStudentId() == id) {
                    return students.get(i);
                }
            }
        return null;
    }

    public boolean updateStudent(int id, String newName, double newGpa) {
        Student student = findStudent(id);
        if(student == null){
            return false;
        }else{
            student.setName(newName);
            student.setGpa(newGpa);
            return true;
        }
    }

    public void displayAllStudents(){
        if(students.isEmpty()){
            System.out.println("No students");
            return;
        }
        for(int i = 0; i < students.size(); i++){
            System.out.println(students.get(i));
        }
    }

    public double calculateAverageGpa(){
        if(students.isEmpty()){
            return 0;
        }
        double total = 0;
        for(int i = 0; i < students.size(); i++){
            total = total + students.get(i).getGpa();
        }
        return total / students.size();
    }

    public Student findStudentWithHighestGpa(){
        if(students.isEmpty()){
            return null;
        }
        Student highest = students.getFirst();

        for(int i = 0; i<students.size(); i++) {
            if (students.get(i).getGpa()  > highest.getGpa()){
                highest = students.get(i);
            }
        }
        return highest;
    }

    public void displayStudentsByGpa() {
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        Comparator<Student> byGpa =
                (s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa());
        students.sort(byGpa);
        for(int i = 0; i < students.size(); i++){
            System.out.println(students.get(i));
        }
    }


    public void displayStudentsByName() {
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        Comparator<Student> byName =
                (s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName());
        students.sort(byName);
        for(int i = 0; i < students.size(); i++){
            System.out.println(students.get(i));
        }
    }


}
