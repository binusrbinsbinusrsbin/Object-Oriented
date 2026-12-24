package hw15;

import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


public class FileSystem{

    private static FileSystem instance=null;
    private LinkedList<Directory> dirs=new LinkedList<Directory>();
    private static ReentrantLock lock=new ReentrantLock();
    private ReentrantReadWriteLock rwlock = new ReentrantReadWriteLock();

    private FileSystem(){

    }

    public static FileSystem getFileSystem(){

        lock.lock();
        
        try{
        
          if(instance==null){
              instance=new FileSystem();
          }
          return instance;
        }
        finally{lock.unlock();}
    }

    public LinkedList<Directory> getRootDirs(){
      rwlock.readLock().lock();
        try{return new LinkedList<Directory>(dirs);}
        finally{rwlock.readLock().unlock(); }
    }

    public void appendRootDir(Directory dir){
        rwlock.writeLock().lock();
        try{        this.dirs.add(dir);}
        finally{rwlock.writeLock().unlock();}

    }
}
