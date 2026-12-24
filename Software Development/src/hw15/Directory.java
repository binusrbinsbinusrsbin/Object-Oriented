package hw15;

import java.time.LocalDateTime;
import java.util.LinkedList;

public class Directory extends FSElement{

    public Directory(Directory parent,String name,int size,LocalDateTime creationTime){

        super(parent,name,size,creationTime);
    }

    private LinkedList<FSElement> children=new LinkedList<FSElement>();

    public LinkedList<FSElement> getChildren(){
      lock.readLock().lock();
        try{        return new LinkedList<FSElement>(children);}
        finally{lock.readLock().unlock(); }

    }
    
    public void accept(FSVisitor vis){
		
		
			lock.readLock().lock();
			try{
				
				vis.visit(this);
				for(int i=0; i<children.size();i++){
					children.get(i).accept(vis);
				}
			}
			finally{lock.readLock().unlock();}
		
	}

    public void appendChild(FSElement child){
        lock.writeLock().lock();
        try{        this.children.add(child);}
        finally{lock.writeLock().unlock();}

    }

    public int countChildren(){
      lock.readLock().lock();
        try{        return this.children.size();}
        finally{lock.readLock().unlock(); }

    }

    public LinkedList<Directory> getSubDirectories(){
      lock.readLock().lock();
        try{       



        LinkedList<Directory> dirs=new LinkedList<Directory>();
		for(int i=0;i<children.size();i++){

            if(children.get(i).isDirectory()==true){
                dirs.add((Directory)children.get(i));
            }
        }
        return dirs;
      }

        finally{lock.readLock().unlock(); }
    }

    public LinkedList<File> getFiles(){

      lock.readLock().lock();
        try{       



        LinkedList<File> files=new LinkedList<File>();
		for(int j=0;j<children.size();j++){

            if(children.get(j).isFile()==true){
                files.add((File)children.get(j));
            }
        }
        return files;
      }

        finally{lock.readLock().unlock(); }



    }

    public int getTotalSize(){


      lock.readLock().lock();
        try{       
        LinkedList<Directory> dirs=getSubDirectories();
        LinkedList<File> files=getFiles();
		int totalsize=0;
		int dirsize=0;
        int filesize=0;
		for(int k=0;k<dirs.size();k++){

			dirsize=dirsize+dirs.get(k).getTotalSize();
        }
		for(int m=0;m<files.size();m++){

			filesize=filesize+files.get(m).getSize();
        }
		totalsize=filesize+dirsize;

        return totalsize;
      }

        finally{lock.readLock().unlock(); }


    }

    public boolean isDirectory(){

        return true;
    }

    public boolean isFile(){

        return false;
    }
}
