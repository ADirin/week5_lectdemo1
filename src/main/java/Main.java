public class Main {
    public static void main(String[] args) {
        // Create DAO instance
        StudentDAO studentDAO = new StudentDAO();
        // Create a new student
        Student student = new Student();
        student.setName("John Doe");
        student.setAge(25);
        // Save the student
        studentDAO.saveStudent(student);
        System.out.println("Student saved: " + student);
        //Find the student by ID
        Student foundStudent = studentDAO.findStudentById(student.getId());
        System.out.println("Student found: " + foundStudent);
        // Update the student
        foundStudent.setAge(30);
        studentDAO.updateStudent(foundStudent);
        System.out.println("Student updated: " + foundStudent);
        // Delete the student
        studentDAO.deleteStudent(foundStudent.getId());
        System.out.println("Student deleted.");
        // Close the DAO

    }
}
