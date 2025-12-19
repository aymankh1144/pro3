import java.util.*;

public class ProductLine {
    Scanner in =new Scanner(System.in);
    public int ID=0;
    public String name="";
    public enum Status{active,stopped,maintenance}
    public Status status = Status.stopped;
    public List<ITask>tasks=new ArrayList<>();
    public ProductLine() {}
    public  ProductLine(int ID,String name,Status status)
    {
        this.ID=ID;
        this.name=name;
        this.status=status;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public ProductLine(Scanner in, int ID, String name, Status status, List<ITask> tasks) {
        this.in = in;
        this.ID = ID;
        this.name = name;
        this.status = status;
        this.tasks = tasks;
    }

    public void addTask(ITask task){
        this.tasks.add(task);
    }

    public void printTask(){
        if (tasks.isEmpty()) {
            System.out.println("the list is empty");
        } else {

           for (ITask task:tasks){
            System.out.println(task);
               System.out.println("_-_ -_- _-_ -_- _-_ -_- _-_ -_- ");

           }
        }
    }

    public void printProductsInLine(){
        if (tasks.isEmpty()) {
            System.out.println("there is no tasks ==> there is no product in this line -_-");
        } else {
            System.out.println("The Product in this line is:");
            for (ITask task:tasks){
                IProduct product=task.requestProduct;
                if (product != null) {
                    System.out.println("Product ID: " + product.ID + ",Product Name: " + product.name + ", Quantity Needed: " + task.quantityNeeded);
                    System.out.println("_-_ -_- _-_ -_- _-_ -_- _-_ -_- ");

                }



            }
        }
    }
}



