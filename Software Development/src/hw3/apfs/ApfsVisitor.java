package hw3.apfs;
import hw3.fs.*;

public interface ApfsVisitor {

	public void visit(ApfsLink apfslink);
	public void visit(ApfsDirectory apfsdirectory);
	public void visit(ApfsFile apfsfile);
}
