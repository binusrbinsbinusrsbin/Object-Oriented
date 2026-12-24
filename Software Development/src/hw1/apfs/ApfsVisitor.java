package hw1.apfs;
import hw1.fs.*;

public interface ApfsVisitor {

	public void visit(ApfsLink apfslink);
	public void visit(ApfsDirectory apfsdirectory);
	public void visit(ApfsFile apfsfile);
}
