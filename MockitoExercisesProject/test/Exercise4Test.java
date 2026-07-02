import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;

public class Exercise4Test {
 @Test
 void testVoidMethod(){
   StudentRepository repo=mock(StudentRepository.class);
   Student s=new Student("Monii");
   doNothing().when(repo).save(s);
   repo.save(s);
   verify(repo).save(s);
 }
}
