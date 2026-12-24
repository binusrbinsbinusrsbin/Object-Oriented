package hw16;

import java.time.LocalDateTime;

public class Link extends FSElement{

    private FSElement target;

    public Link(Directory parent,String name,int size,LocalDateTime creationTime,FSElement target){

        super(parent, name, size, creationTime);
        this.target = target;
    }
    public void accept(FSVisitor vis){
			lock.readLock().lock();
			try{vis.visit(this);}
			finally{lock.readLock().unlock();}
	}

    public FSElement getTarget(){
      lock.readLock().lock();
        try{return this.target;}
        finally{lock.readLock().unlock(); }
    }

    public boolean isDirectory(){

        return false;
    }

    public boolean isFile(){

        return false;
    }
}
