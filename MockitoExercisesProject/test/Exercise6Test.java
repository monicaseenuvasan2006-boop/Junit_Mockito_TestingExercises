import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

public class Exercise6Test {
 @Test
 void testOrder(){
   StudentRepository repo=mock(StudentRepository.class);
   repo.login();
   repo.fetchData();
   repo.logout();
   InOrder order=inOrder(repo);
   order.verify(repo).login();
   order.verify(repo).fetchData();
   order.verify(repo).logout();
 }
}
