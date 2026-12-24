package hw9;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.LinkedList;
import java.time.LocalDateTime;

public class FileSystemTest{


    @Test
    public void multipleThreads() throws InterruptedException{

      FileSystem[] fs=new FileSystem[2];
      
      Thread t1=new Thread(new Runnable(){
        public void run(){
        
          fs[0]=FileSystem.getFileSystem();
        }
      });
        
      Thread t2=new Thread(new Runnable(){
        public void run(){
        
          fs[1]=FileSystem.getFileSystem();
        }
      });        
      
      t1.start();
      t2.start();
      t1.join();
      t2.join();
      
      
      
      assertSame(fs[0],fs[1]);
      assertNotNull(fs[0]);
      assertNotNull(fs[1]);
    
  }
}
