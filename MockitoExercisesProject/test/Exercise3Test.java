import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;

public class Exercise3Test {
 @Test
 void testArgumentMatcher(){
   StudentRepository repo=mock(StudentRepository.class);
   when(repo.findStudent(eq("Monii"),anyInt())).thenReturn(new Student("Monii"));
   repo.findStudent("Monii",21);
   verify(repo).findStudent(eq("Monii"),anyInt());
 }
}
