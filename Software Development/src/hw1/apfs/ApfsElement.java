package hw1.apfs;

import java.time.LocalDateTime;
import hw1.fs.*;

public class ApfsElement extends FSElement{

	private String owner,sum,filetype;
	private LocalDateTime lastModified;

	public ApfsElement(ApfsDirectory parent, String name, int size, LocalDateTime creationTime, String filetype,String owner,LocalDateTime lastModified,String sum){

		super(parent, name, size, creationTime);
		this.owner=owner;
		this.lastModified = lastModified;
		this.sum=sum;
		this.filetype=filetype;
	}

	public void accept(ApfsVisitor visitor){

	}

	public String getfiletype(){

		return filetype;
	}

	public LocalDateTime getLastModified(){

		return lastModified;
	}

	public void setLastModified(){

		this.lastModified=lastModified;
	}

	public String getowner(){

		return owner;
	}

	public String getsum(){

		return sum;
	}

	public boolean isDirectory(){

		return true;
	}

	public boolean isFile(){

		return false;
	}
}
