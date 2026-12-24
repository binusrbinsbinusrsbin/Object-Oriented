package hw3.apfs;

import hw3.fs.*;
import java.util.LinkedList;
import java.util.stream.Stream;

public class ApfsFileCrawlingVisitor implements ApfsVisitor{

	private LinkedList<ApfsFile> quarantine=new LinkedList<ApfsFile>();

	public void visit(ApfsDirectory dir){

		return;
	}

	public void visit(ApfsFile file){

		quarantine.add(file);

	}

	public void visit(ApfsLink link){

		return;
	}

	public LinkedList<ApfsFile> getlist(){

		return quarantine;
	}

	public Stream<ApfsFile> files(){

		Stream<ApfsFile> a=quarantine.stream();
		return a;

	}
}
