package hw14;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicBoolean;

public class FileSystemRunnable implements Runnable{
	private FileSystem fs;
  private AtomicBoolean done= new AtomicBoolean(false);
	
	public FileSystemRunnable(FileSystem fs) {
		this.fs = fs;
	}

  public void setDone(){
    done.set(true);
  }
	
	public void run(){
  			for(int i = 0; i < 100; i++){

          if(done.get()){
            break;
          }
          fs.appendRootDir(new Directory(null,"dir",0,LocalDateTime.now()));
          fs.getRootDirs();
          FileSystem.getFileSystem();
        try{
				  Thread.sleep(1+(long)(Math.random()*10));
			  }
		catch(InterruptedException z){continue;}
	}
}
}
