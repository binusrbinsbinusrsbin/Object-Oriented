package hw16;

import java.time.LocalDateTime;

public class File extends FSElement{

    public File(Directory parent,String name,int size,LocalDateTime creationTime){

        super(parent,name,size,creationTime);
    }
    
    public void accept(FSVisitor vis){
			lock.readLock().lock();
			try{vis.visit(this);}
			finally{lock.readLock().unlock();}
	}

    public boolean isDirectory(){

        return false;
    }

    public boolean isFile(){

        return true;
    }
}
