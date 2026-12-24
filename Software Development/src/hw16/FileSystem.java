package hw16;

import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.ConcurrentLinkedQueue;


public class FileSystem{

    private static FileSystem instance=null;
    private ConcurrentLinkedQueue<Directory> dirs=new ConcurrentLinkedQueue<Directory>();
    private static ReentrantLock lock=new ReentrantLock();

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
    	return new LinkedList<Directory>(dirs);
    }

    public void appendRootDir(Directory dir){
        this.dirs.add(dir);
    }
}
