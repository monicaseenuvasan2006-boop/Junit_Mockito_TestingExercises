import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class ParameterizedLoggingExample {
    private static final Logger logger = LoggerFactory.getLogger(ParameterizedLoggingExample.class);
    public static void main(String[] args){
        String name="Monii";
        int age=21;
        logger.info("Student Name: {}, Age: {}",name,age);
        logger.debug("User {} logged in successfully.",name);
    }
}