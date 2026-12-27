import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class StudentManagerTest {

    @Test
    public void testAddStudent() {
        StudentManager manager = new StudentManager();

        Student student = new Student("Nate", 1106, 3.3);

        boolean result = manager.addStudent(student);

        assertTrue(result);
    }

    @Test
    public void testDuplicateStudentId(){
        StudentManager manager = new StudentManager();

        Student student = new Student("Nate", 1106, 3.3);
        Student student1 = new Student("Ronaldo", 1106, 3.8);

        boolean result = manager.addStudent(student);
        boolean result1 = manager.addStudent(student1);

        assertTrue(result);
        assertFalse(result1);
    }

    @Test
    public void testFindStudent(){
        StudentManager manager = new StudentManager();

        Student student = new Student("Nate", 1106, 3.3);
        manager.addStudent(student);
        Student result1 = manager.findStudent(1106);

        assertNotNull(result1);
        assertEquals("Nate", result1.getName());

    }

    @Test
    public void testFindNotStudent(){
        StudentManager manager = new StudentManager();

        Student result1 = manager.findStudent(9000);

        assertNull(result1);

    }

    @Test
    public void testRemoveStudent(){
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);

        manager.addStudent(student);
        boolean result = manager.removeStudent(1106);

        assertTrue(result);
        Student result1 = manager.findStudent(1106);
        assertNull(result1);
    }

    @Test
    public void testUpdateStudent(){
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);

        manager.addStudent(student);
        boolean result = manager.updateStudent(1106, "Carti", 0.1);
        Student student1 = manager.findStudent(1106);

        assertTrue(result);
        assertEquals("Carti", student1.getName());
        assertEquals(0.1, student1.getGpa(), 0.001);
    }


    @Test
    public void testUpdateStudentNotFound(){
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);

        manager.addStudent(student);
        boolean result = manager.updateStudent(1107, "Carti", 0.1);
        Student student1 = manager.findStudent(1107);

        assertFalse(result);
        assertNull(student1);
        assertEquals("Nate", student.getName());
        assertEquals(3.3, student.getGpa(), 0.001);
    }

    @Test
    public void testRemoveStudentNotFound(){
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);

        manager.addStudent(student);
        boolean result = manager.removeStudent(1107);
        Student student1 = manager.findStudent(1106);

        assertFalse(result);
        assertNotNull(student1);
    }

    @Test
    public void testCalculateAverageGpa(){
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);
        Student student1 = new Student("Goat", 9999, 2.8);
        Student student2 = new Student("Dave", 1406, 2.5);

        manager.addStudent(student);
        manager.addStudent(student1);
        manager.addStudent(student2);

        double result = manager.calculateAverageGpa();
        assertEquals(2.87,  result, 0.01);
    }

    @Test
    public void testfindStudentWithHighestGpa(){
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);
        Student student1 = new Student("Goat", 9999, 2.8);
        Student student2 = new Student("Dave", 1406, 2.5);

        manager.addStudent(student);
        manager.addStudent(student1);
        manager.addStudent(student2);

        Student result = manager.findStudentWithHighestGpa();
        assertEquals("Nate", result.getName());
    }

    @Test
    public void testFindStudentWithHighestGpaEmpty(){
        StudentManager manager = new StudentManager();

        Student result = manager.findStudentWithHighestGpa();
        assertNull(result);
    }

    @Test
    public void testCalculateAverageGpaEmpty(){
        StudentManager manager = new StudentManager();

        double result = manager.calculateAverageGpa();
        assertEquals(0.0, result);
    }

    @Test
    public void testDisplayAllStudents() {
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);

        manager.addStudent(student);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        manager.displayAllStudents();
        System.setOut(originalOut);
        assertTrue(output.toString().contains("Nate"));
    }

    @Test
    public void testDisplayAllStudentsEmpty() {
        StudentManager manager = new StudentManager();


        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        manager.displayAllStudents();
        System.setOut(originalOut);
        assertTrue(output.toString().contains("No students"));
    }

    @Test
    public void testDisplayStudentsByGpa() {
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1346, 2.5);
        Student student1 = new Student("Nathan", 1106, 3.7);
        Student student2 = new Student("Nathaniel", 5938, 0.1);

        manager.addStudent((student));
        manager.addStudent(student1);
        manager.addStudent(student2);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        System.setOut(new PrintStream(output));

        manager.displayStudentsByGpa();

        System.setOut(originalOut);

        String result = output.toString();

        assertTrue(result.indexOf("Nathan, ID: 1106") <
                result.indexOf("Nate, ID: 1346"));

        assertTrue(result.indexOf("Nate, ID: 1346") <
                result.indexOf("Nathaniel, ID: 5938"));
    }

    @Test
    public void testDisplayStudentsByName() {
        StudentManager manager = new StudentManager();
        Student student = new Student("Mary", 1346, 2.5);
        Student student1 = new Student("Nathan", 1106, 3.7);
        Student student2 = new Student("Alan", 5938, 0.1);
        Student student3 = new Student("alex", 9372, 2.3);

        manager.addStudent((student));
        manager.addStudent(student1);
        manager.addStudent(student2);
        manager.addStudent(student3);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        System.setOut(new PrintStream(output));

        manager.displayStudentsByName();

        System.setOut(originalOut);

        String result = output.toString();

        assertTrue(result.indexOf("Alan, ID: 5938") <
                result.indexOf("Mary, ID: 1346"));

        assertTrue(result.indexOf("Mary, ID: 1346") <
                result.indexOf("Nathan, ID: 1106"));

        assertTrue(result.indexOf("Alan, ID: 5938") <
                result.indexOf("alex, ID: 9372"));

        assertTrue(result.indexOf("alex, ID: 9372") <
                result.indexOf("Mary, ID: 1346"));
    }

    @Test
    public void testAddStudentBlankName(){
        StudentManager manager = new StudentManager();
        Student student = new Student(" ", 1346, 2.5);

        boolean result = manager.addStudent(student);

        assertFalse(result);
    }

    @Test
    public void testAddStudentNull() {
        StudentManager manager = new StudentManager();

        boolean result = manager.addStudent(null);

        assertFalse(result);

    }

    @Test
    public void testUpdateStudentInvalidGpa() {
        StudentManager manager = new StudentManager();
        Student student = new Student("Nate", 1106, 3.3);
        manager.addStudent(student);

        boolean result = manager.updateStudent(1106, "Noah", 5.9);

        assertFalse(result);
        assertEquals(3.3, manager.findStudent(1106).getGpa(), 0.001);
    }


}