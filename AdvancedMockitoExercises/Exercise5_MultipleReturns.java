import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
interface Repository{String getData();} class Service{private Repository r; Service(Repository r){this.r=r;} String processData(){return "Processed "+r.getData();}}
public class Exercise5_MultipleReturns{@Test void test(){Repository r=mock(Repository.class); when(r.getData()).thenReturn("First Mock Data","Second Mock Data"); Service s=new Service(r); assertEquals("Processed First Mock Data",s.processData()); assertEquals("Processed Second Mock Data",s.processData());}}