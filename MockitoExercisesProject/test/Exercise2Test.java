import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;

public class Exercise2Test {
 @Test
 void testVerify(){
   ExternalApi api=mock(ExternalApi.class);
   MyService service=new MyService(api);
   service.fetchData();
   verify(api).getData();
 }
}
