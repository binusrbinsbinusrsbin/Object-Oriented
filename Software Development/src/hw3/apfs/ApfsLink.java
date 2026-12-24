package hw3.apfs;

import java.time.LocalDateTime;
import hw3.fs.*;

public class ApfsLink extends ApfsElement{

	private ApfsElement target;

	public ApfsLink(ApfsDirectory parent, String name, int size, LocalDateTime creationTime, String filetype, String owner,LocalDateTime lastModified,String sum,ApfsElement target){

		super(parent, name, size, creationTime,filetype,owner, lastModified,sum);
		this.target = target;
	}

	public void accept(ApfsVisitor visitor){

		visitor.visit(this);
	}

	public ApfsElement getTarget(){

		return target;
	}

	public boolean isDirectory(){

		return false;
	}

	public boolean isFile(){

		return false;
	}
}
