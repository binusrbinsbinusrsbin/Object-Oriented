package hw14;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

public class FileRunnable implements Runnable{
	private File f;
  private AtomicBoolean done= new AtomicBoolean(false);
	
	public FileRunnable(File f) {
		this.f = f;
	}

  public void setDone(){
    done.set(true);
  }
	
	public void run(){
			for(int i = 0; i < 100; i++){
          if(done.get()){
          break;
        }
          f.setSize(7);
          f.getName();
          f.getSize();
          f.getParent();
        try{
				  Thread.sleep(1+(long)(Math.random()*10));
			  }
		catch(InterruptedException z){continue;}
    }
  }
}
