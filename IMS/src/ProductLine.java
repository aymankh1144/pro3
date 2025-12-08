import java.util.*;

public class ProductLine {
    public int ID=0;
    public String name="";
    public enum Status{active,stopped,maintenance}
    public Status status = Status.stopped;
    public List<ITask>tasks=new ArrayList<ITask>();
    public ProductLine() {}
    public  ProductLine(int ID,String name,Status status)
    {
        this.ID=ID;
        this.name=name;
        this.status=status;
    }
    public  ProductLine(int ID,String name,Status status,List<ITask>tasks)
    {
        this.ID=ID;
        this.name=name;
        this.status=status;
        this.tasks=tasks;
    }
}
