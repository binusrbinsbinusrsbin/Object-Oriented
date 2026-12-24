package hw14;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

public class LinkRunnable implements Runnable{
	private Link l;
  private AtomicBoolean done= new AtomicBoolean(false);
	
	public LinkRunnable(Link l) {
		this.l = l;
	}

  public void setDone(){
    done.set(true);
  }
	
	public void run(){
  			for(int i = 0; i < 100; i++){

          if(done.get()){
            break;
          }
          l.setSize(7);
            l.getTarget();
          l.getName();
          l.getSize();
          l.getParent();
        try{
				  Thread.sleep(1+(long)(Math.random()*10));
			  }
		catch(InterruptedException z){continue;}
	}
}
}
