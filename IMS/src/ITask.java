import java.sql.Date;
public interface ITask {
    public int ID = 0;
    public IProduct requestProduct = null;
    public int quantityNeeded = 0;
    public String customer = "";
    public Date startDate = null;
    public Date deliveryDate = null;
    public enum Status {inProcess, completed, canceled}
    public Status status = Status.inProcess;
    public ProductLine itsProductLine = null;
    public byte percentageOfCompletion = 0;


}