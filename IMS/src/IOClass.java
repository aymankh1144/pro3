
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class IOClass {
    ArrayList<Item> items=new ArrayList<>();
    File p =new File("test.txt");
    ObjectOutputStream oos;
Scanner in=new Scanner(System.in);
   public void add_Item() {

        try {
            System.out.println("to add an Item please insert id_Item, name_Item price quantity, min_Limit and type_Of_Item");
            items.add(new Item(in.nextInt(), in.next(),in.nextFloat(),in.nextInt(),in.nextInt(),in.next() ));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
 public void save_Item(){
        try {
            oos = new ObjectOutputStream(new FileOutputStream(p));
            oos.writeObject(items);

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    ObjectInputStream ois;

    public boolean raed_Item() {
        try {
            ois = new ObjectInputStream(new FileInputStream(p));
            items = (ArrayList<Item>) ois.readObject();
            for (Item a : items) System.out.println(a);
        } catch (IOException | ClassNotFoundException ex) {
            throw new RuntimeException(ex);
        }
        return true;
    }





}
