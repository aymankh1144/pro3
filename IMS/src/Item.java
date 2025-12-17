

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.Serializable;

public class Item implements Serializable {
    public int id_Item=0;
    public String name_Item=null;
    public float price=0;
    public int quantity=0;
    public int min_Limit=0;
    public String type_Of_Item=null;





    public Item(int id_Item, String name_Item, float price, int quantity, int min_Limit, String type_Of_Item) throws FileNotFoundException {
        this.id_Item = id_Item;
        this.name_Item = name_Item;
        this.price = price;
        this.quantity = quantity;
        this.min_Limit = min_Limit;
        this.type_Of_Item = type_Of_Item;
    }

    @Override
    public String toString() {
        return "Item{" +
                "id_Item=" + id_Item +
                ", name_Item='" + name_Item + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", min_Limit=" + min_Limit +
                ", type_Of_Item='" + type_Of_Item + '\'' +
                '}';
    }

    public Boolean isEmpty()
    {
        return (id_Item==0||name_Item==null||price==0||quantity==0||min_Limit==0||type_Of_Item==null);
    }

    public boolean save()throws Exception {
        if(isEmpty())
        {
            System.out.println("some element from item haven't value");
            return false;
        }
        return true;
    }


}
