import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
interface Repository{String getData();}
class Service{private Repository repository; Service(Repository repository){this.repository=repository;} String processData(){return "Processed "+repository.getData();}}
public class Exercise1_MockRepository{@Test void test(){Repository r=mock(Repository.class); when(r.getData()).thenReturn("Mock Data"); Service s=new Service(r); assertEquals("Processed Mock Data",s.processData());}}