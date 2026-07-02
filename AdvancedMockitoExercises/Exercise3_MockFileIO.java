import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
interface FileReader{
    String read();
} 
interface FileWriter{
    void write(String d);
}
 class FileService{
    private FileReader r; 
    FileService(FileReader r,FileWriter w)
    {this.r=r;} 
    String processFile()
    {return "Processed "+r.read();

    }
}
public class Exercise3_MockFileIO{
    @Test
     void test(){
        FileReader r=mock(FileReader.class); 
        FileWriter w=mock(FileWriter.class); 
        when(r.read()).thenReturn("Mock File Content"); 
        FileService s=new FileService(r,w); 
        assertEquals("Processed Mock File Content",s.processFile());
    }
}