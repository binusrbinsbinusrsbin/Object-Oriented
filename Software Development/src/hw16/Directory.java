package hw16;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Directory extends FSElement{

    public Directory(Directory parent,String name,int size,LocalDateTime creationTime){

        super(parent,name,size,creationTime);
    }

    private ConcurrentLinkedQueue<FSElement> children=new ConcurrentLinkedQueue<FSElement>();

    public LinkedList<FSElement> getChildren(){
    
		return new LinkedList<FSElement>(children);

    }
    
    public void accept(FSVisitor vis){
		
				
	vis.visit(this);
	children.forEach(e->e.accept(vis));

		
	}

    public void appendChild(FSElement child){
        this.children.add(child);

    }

    public int countChildren(){

        return this.children.size();


    }

    public LinkedList<Directory> getSubDirectories(){


        LinkedList<Directory> dirs=new LinkedList<Directory>();

	children.forEach(e->{
		if(e.isDirectory()==true){
		
			dirs.add((Directory)e);
			
		}


        });
        
        return dirs;

    }

    public LinkedList<File> getFiles(){



        LinkedList<File> files=new LinkedList<File>();
        
        
        children.forEach(e->{
        
        	if(e.isFile()==true){
        	
        		files.add((File)e);
        
            	}
        });
        
        return files;

    }

    public int getTotalSize(){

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

    public boolean isDirectory(){

        return true;
    }

    public boolean isFile(){

        return false;
    }
}
