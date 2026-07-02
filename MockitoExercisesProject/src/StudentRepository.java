public interface StudentRepository {
    Student findStudent(String name,int age);
    void save(Student student);
    void delete(Student student);
    void login();
    void fetchData();
    void logout();
}
