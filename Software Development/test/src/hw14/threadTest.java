package hw14;

import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import java.time.LocalDateTime;

public class threadTest{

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
    private static FileSystem fs;

    @BeforeAll
    public static void fixture(){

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
        fs=FileSystem.getFileSystem();
        fs.appendRootDir(root);
    }

	@Test
	public void TerminationTest() throws InterruptedException {

		DirectoryRunnable[] dirs = new DirectoryRunnable[10];
		FileRunnable[] files = new FileRunnable[10];
		LinkRunnable[] links = new LinkRunnable[10];
    FileSystemRunnable[] fss = new FileSystemRunnable[10];
		Thread[] dirThreads = new Thread[10];
		Thread[] fileThreads = new Thread[10];
		Thread[] fsThreads = new Thread[10];
    Thread[] linkThreads = new Thread[10];

		for(int i = 0; i < 10; i++){
			dirs[i] = new DirectoryRunnable(root);
			files[i] = new FileRunnable(a);
			links[i] = new LinkRunnable(x);
      fss[i] = new FileSystemRunnable(fs);

			dirThreads[i] = new Thread(dirs[i]);
			fileThreads[i] = new Thread(files[i]);
			fsThreads[i] = new Thread(fss[i]);
      linkThreads[i]=new Thread(links[i]);

			dirThreads[i].start();
			fileThreads[i].start();
			linkThreads[i].start();
      fsThreads[i].start();
		}

		Thread.sleep(60);

		for(int i = 0; i < 10; i++){

			dirs[i].setDone();
			files[i].setDone();
			links[i].setDone();
      fss[i].setDone();

			dirThreads[i].interrupt();
			fileThreads[i].interrupt();
			linkThreads[i].interrupt();
      fsThreads[i].interrupt();
		}

		for(int i = 0; i < 10; i++){
			dirThreads[i].join();
			fileThreads[i].join();
			linkThreads[i].join();
      fsThreads[i].join();
			assertFalse(dirThreads[i].isAlive());
			assertFalse(fileThreads[i].isAlive());
			assertFalse(linkThreads[i].isAlive());
      assertFalse(fsThreads[i].isAlive());
		}
	}
}
