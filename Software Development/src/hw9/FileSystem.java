package hw9;

import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;


public class FileSystem{

    private static FileSystem instance=null;
    private LinkedList<Directory> dirs=new LinkedList<Directory>();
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

        return dirs;
    }

    public void appendRootDir(Directory dir){

        this.dirs.add(dir);
    }
}
