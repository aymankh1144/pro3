import java.sql.Date;
public class Task implements ITask
{
    public int ID;
    public IProduct requestProduct;
    public int quantityNeeded;
    public String customer;
    public Date startDate;
    public Date deliveryDate;
    public enum Status{inProcess,completed,canceled}
    public Status status = Status.inProcess;
    public ProductLine itsProductLine=null;
    public byte percentageOfCompletion=0;
    public Task(){}
    public Task(int ID,IProduct requestProduct,int quantityNeeded,String customer,Date startDate,Date deliveryDate,
                Status status, ProductLine itsProductLine,byte percentageOfCompletion)
    {
        this.ID=ID;
        this.requestProduct=requestProduct;
        this.status=status;
        this.quantityNeeded=quantityNeeded;
        this.customer=customer;
        this.startDate=startDate;
        this.deliveryDate=deliveryDate;
        this.percentageOfCompletion=percentageOfCompletion;
        this.itsProductLine=itsProductLine;
    }
}
