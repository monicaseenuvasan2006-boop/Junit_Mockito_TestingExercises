import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;

public class Exercise5Test {
 @Test
 void testMultipleReturns(){
   ExternalApi api=mock(ExternalApi.class);
   when(api.getData()).thenReturn("First","Second");
   assertEquals("First",api.getData());
   assertEquals("Second",api.getData());
 }
}
