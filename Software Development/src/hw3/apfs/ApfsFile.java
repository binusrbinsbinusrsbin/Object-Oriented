package hw3.apfs;

import java.time.LocalDateTime;
import hw3.fs.*;

public class ApfsFile extends ApfsElement{

	public ApfsFile(ApfsDirectory parent, String name, int size, LocalDateTime creationTime, String filetype, String owner,LocalDateTime lastModified,String sum){

		super(parent, name, size, creationTime, filetype,owner,lastModified,sum);
	}

	public void accept(ApfsVisitor visitor){

		visitor.visit(this);
	}

	public boolean isDirectory(){

		return false;
	}

	public boolean isFile(){

		return true;
	}
}
