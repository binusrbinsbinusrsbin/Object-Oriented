package hw15;
import java.util.LinkedList;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicBoolean;

public class FileCrawlingVisitor implements FSVisitor{

	private LinkedList<File> quarantine=new LinkedList<File>();

	private AtomicBoolean done=new AtomicBoolean(false);
	
	public void setDone(){done.set(true);}

	public void visit(Directory dir){

		return;
	}

	public void visit(File file){
		
		if(done.get()){return;}

		quarantine.add(file);
		
		try{Thread.sleep(1+(long)(Math.random()*10));}
		catch(InterruptedException z){return;}

	}
	
	

	public void visit(Link link){

		return;
	}

	public LinkedList<File> getlist(){

		return quarantine;
	}

	public Stream<File> files(){

		Stream<File> a=quarantine.stream();
		return a;

	}
}
