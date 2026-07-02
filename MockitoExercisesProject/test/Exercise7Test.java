import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;

public class Exercise7Test {
 @Test
 void testVoidException(){
   StudentRepository repo=mock(StudentRepository.class);
   Student s=new Student("Monii");
   doThrow(new RuntimeException("Delete Failed")).when(repo).delete(s);
   assertThrows(RuntimeException.class,()->repo.delete(s));
   verify(repo).delete(s);
 }
}
