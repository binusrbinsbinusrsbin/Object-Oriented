package hw16;

import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public abstract class FSElement{

    private Directory parent;
    private String name;
    private int size;
    private LocalDateTime creationTime;

    protected ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public FSElement(Directory parent,String name,int size,LocalDateTime creationTime){

        this.parent=parent;
        this.name=name;
        this.size=size;
        this.creationTime=creationTime;
    }
    
    public abstract void accept(FSVisitor vis);

    public Directory getParent(){
      lock.readLock().lock();
        try{return this.parent;}
        finally{lock.readLock().unlock(); }
    }

    public void setName(String name){
        lock.writeLock().lock();
        try{this.name = name;}
        finally{lock.writeLock().unlock();}
    }


    public String getName(){
      lock.readLock().lock();
        try{return this.name;}
        finally{lock.readLock().unlock(); }
    }

    public void setSize(int size){
        lock.writeLock().lock();
        try{this.size= size;}
        finally{lock.writeLock().unlock();}
    }

    public int getSize(){
      lock.readLock().lock();
        try{return this.size;}
        finally{lock.readLock().unlock(); }
    }

    public void setCreationTime(LocalDateTime creationTime){
        lock.writeLock().lock();
        try{this.creationTime= creationTime;}
        finally{lock.writeLock().unlock();}
    }

    public LocalDateTime getCreationTime(){
      lock.readLock().lock();
        try{return this.creationTime;}
        finally{lock.readLock().unlock(); }
    }

    public abstract boolean isDirectory();
    public abstract boolean isFile();

}
