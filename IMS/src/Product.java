import java.util.Map;
public class Product implements IProduct{
    public int ID;
    public String name;
    public Map<Item,Integer> items;
    public Product(int ID,String name,Map<Item,Integer> items)
    {
        this.ID=ID;
        this.name=name;
        this.items=items;
    }
    public Product(){}
}
