import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class StudentDAO {
    private EntityManagerFactory emf;
    public StudentDAO() {
        // Initialize EntityManagerFactory
        // the name string name is taking from persistence.xml <persistence-unit name="HibernateMariaDBExample">
        emf = Persistence.createEntityManagerFactory("HibernateMariaDBExample");
    }    // Save a student to the database
    public void saveStudent(Student student) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(student);
        em.getTransaction().commit();
        em.close();
    }
    // Find a student by ID
    public Student findStudentById(int id) {
        EntityManager em = emf.createEntityManager();
        Student student = em.find(Student.class, id);
        em.close();
        return student;    }
    // Update a student
    public void updateStudent(Student student) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(student);
        em.getTransaction().commit();
        em.close();
    }
    // Delete a student
    public void deleteStudent(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Student student = em.find(Student.class, id);
        if (student != null) {
            em.remove(student);        }
        em.getTransaction().commit();
        em.close();    }
}

