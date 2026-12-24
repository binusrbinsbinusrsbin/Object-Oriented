package hw16;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ConcurrentLinkedQueue;

public class CrawlingRunnable implements Runnable{
	private Directory d;
	private FileCrawlingVisitor vis = new FileCrawlingVisitor();
	private ConcurrentLinkedQueue<File> sharedFiles;

	
  //private AtomicBoolean done= new AtomicBoolean(false);
	
	public CrawlingRunnable(Directory d,ConcurrentLinkedQueue<File> sharedFiles) {
		this.d=d;
		this.sharedFiles=sharedFiles;
	}

  public void setDone(){
    vis.setDone();
  }
	
	public void run(){
		
		d.accept(vis);
		sharedFiles.addAll(vis.getlist());

		/*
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
		*/
	}
}

