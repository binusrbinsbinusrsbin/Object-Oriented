package hw15;

import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CrawlingTest{

    private static Directory root;
    private static Directory home;
    private static Directory applications;
    private static Directory code;
    private static File a;
    private static File b;
    private static File c;
    private static File d;
    private static File e;
    private static File f;
    private static LocalDateTime time;
    private static Link x;
    private static Link y;
    //private static FileSystem fs;
    private static Directory drive1;
    private static Directory drive2;    
    private static Directory drive3;

    public static Directory makeDrive(){

        time=LocalDateTime.now();
        root=new Directory(null,"root",0,time);
        home=new Directory(root,"home",0,time);
        applications=new Directory(root,"applications",0,time);
        code=new Directory(home,"code",0,time);
        a=new File(applications,"a",1,time);
        b=new File(applications,"b",1,time);
        c=new File(home,"c",1,time);
        d=new File(home,"d",1,time);
        e=new File(code,"e",1,time);
        f=new File(code,"f",1,time);
		x=new Link(home,"x",0,time,applications);
		y=new Link(code,"y",0,time,b);
        root.appendChild(home);
        root.appendChild(applications);
        applications.appendChild(a);
        applications.appendChild(b);
        home.appendChild(code);
        home.appendChild(c);
        home.appendChild(d);
        code.appendChild(e);
        code.appendChild(f);
        home.appendChild(x);
        code.appendChild(y);
        //fs=FileSystem.getFileSystem();
        //fs.appendRootDir(root);
        return root;
    }
    
        @BeforeAll
        public static void fixture(){
        	drive1=makeDrive();
        	drive2=makeDrive();
        	drive3=makeDrive();
        
        }

	@Test
	public void TerminationTest() throws InterruptedException {


        	LinkedList<File> sharedFiles = new LinkedList<File>();
        	ReentrantLock sharedLock = new ReentrantLock();

        	CrawlingRunnable run1 = new CrawlingRunnable(drive1, sharedFiles, sharedLock);
        	CrawlingRunnable run2 = new CrawlingRunnable(drive2, sharedFiles, sharedLock);
        	CrawlingRunnable run3 = new CrawlingRunnable(drive3, sharedFiles, sharedLock);
        	Thread thread1 = new Thread(run1);
        	Thread thread2 = new Thread(run2);
        	Thread thread3 = new Thread(run3);
        	thread1.start();
        	thread2.start();
        	thread3.start();

        	Thread.sleep(9);

        	run1.setDone();
        	run2.setDone();
        	run3.setDone();
        	thread1.interrupt();
        	thread2.interrupt();
        	thread3.interrupt();

        	thread1.join();
        	thread2.join();
        	thread3.join();
        	
        	
        	sharedLock.lock();
        	try{
			assertFalse(sharedFiles.isEmpty()); 
			assertTrue(sharedFiles.size() < 18);
        	}
        	finally{
            		sharedLock.unlock();
        	}

        	
        	assertFalse(thread1.isAlive());
        	assertFalse(thread2.isAlive());
        	assertFalse(thread3.isAlive());

	}
}
