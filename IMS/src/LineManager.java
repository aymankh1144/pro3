import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Scanner;


public class LineManager {
    Scanner in =new Scanner(System.in);


    private List<ProductLine> allLines;

    public LineManager() {
        this.allLines = new ArrayList<>();
    }

    public void addLine(ProductLine line) {
        this.allLines.add(line);
    }


    public ProductLine findLineById() {
        System.out.println("enter line ID ");
        int id= in.nextInt();
        for (ProductLine productLine : allLines) {
            if (productLine.getID() == id) {
                productLine.printTask();
                return productLine;
            }
        }
        System.out.println("wrong Id");

        return null;
    }

    public ProductLine findLineByName() {
        System.out.println("Enter line name.");
        String lineName=in.next();
        for (ProductLine productLine : allLines) {
            if (productLine.getName().equals(lineName)) {
               productLine.printTask();
                return productLine;
            }
        }
        System.out.println("wrong name");
        return null;
    }
    public ProductLine printProduct_OF_LineByName() {
        System.out.println("Enter line name.");
        String lineName=in.next();
        for (ProductLine productLine : allLines) {
            if (productLine.getName().equals(lineName)) {
                productLine.printProductsInLine();
                return productLine;
            }
        }
        System.out.println("wrong name");
        return null;
    }

    public ProductLine printProduct_OF_LineById() {
        System.out.println("enter line ID ");
        int id= in.nextInt();
        for (ProductLine productLine : allLines) {
            if (productLine.getID() == id) {
                productLine.printProductsInLine();
                return productLine;
            }
        }
        System.out.println("wrong Id");

        return null;
    }

    public ProductLine printProduct_OF_All_Line() {
;
        for (ProductLine productLine : allLines) {

                productLine.printProductsInLine();
                return productLine;
            }
        return null;
    }

}

