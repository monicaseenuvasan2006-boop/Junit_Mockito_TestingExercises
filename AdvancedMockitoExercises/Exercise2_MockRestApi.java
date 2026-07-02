import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
interface RestClient{String getResponse();}
class ApiService{private RestClient c; ApiService(RestClient c){this.c=c;} String fetchData(){return "Fetched "+c.getResponse();}}
public class Exercise2_MockRestApi{@Test void test(){RestClient c=mock(RestClient.class); when(c.getResponse()).thenReturn("Mock Response"); ApiService s=new ApiService(c); assertEquals("Fetched Mock Response",s.fetchData());}}