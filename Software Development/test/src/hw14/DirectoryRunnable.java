package hw14;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicBoolean;

public class DirectoryRunnable implements Runnable{
	private Directory d;
  private AtomicBoolean done= new AtomicBoolean(false);
	
	public DirectoryRunnable(Directory d) {
		this.d=d;
	}

  public void setDone(){
    done.set(true);
  }
	
	public void run(){
  			for(int i = 0; i < 100; i++){

          if(done.get()){
            break;
          }
          d.appendChild(new File(d,"fff",3,LocalDateTime.now()));
          d.getName();
          d.getSize();
          d.getParent();
          d.getSubDirectories();
        try{
				  Thread.sleep(1+(long)(Math.random()*10));
			  }
		catch(InterruptedException z){continue;}
	}
}
}
