import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
interface NetworkClient{String connect();} class NetworkService{private NetworkClient c; NetworkService(NetworkClient c){this.c=c;} String connectToServer(){return "Connected to "+c.connect();}}
public class Exercise4_MockNetwork{@Test void test(){NetworkClient c=mock(NetworkClient.class); when(c.connect()).thenReturn("Mock Connection"); NetworkService s=new NetworkService(c); assertEquals("Connected to Mock Connection",s.connectToServer());}}