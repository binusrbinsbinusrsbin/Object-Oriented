package hw15;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;

public class CrawlingRunnable implements Runnable{
	private Directory d;
	private FileCrawlingVisitor vis = new FileCrawlingVisitor();
	private LinkedList<File> sharedFiles;
	private ReentrantLock sharedLock;
	
  //private AtomicBoolean done= new AtomicBoolean(false);
	
	public CrawlingRunnable(Directory d,LinkedList<File> sharedFiles,ReentrantLock sharedLock) {
		this.d=d;
		this.sharedFiles=sharedFiles;
		this.sharedLock=sharedLock;
	}

  public void setDone(){
    vis.setDone();
  }
	
	public void run(){
		
		d.accept(vis);
		sharedLock.lock();
		try{sharedFiles.addAll(vis.getlist());}
		finally{sharedLock.unlock();}
		
		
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

