package Operations;

import Database.Database;
import models.Order;
import models.User;

import java.util.ArrayList;

import static com.library.management.Main.sc;

public class ViewOrders implements IOOperation{
    @Override
    public void oper(Database db, User user) {
        System.out.print("Enter book name:");
        sc.nextLine();
        String bookname = sc.nextLine();
        int i = db.getBookByName(bookname);
        if(i<=-1){
            System.out.println("Book does not exist");
        }else{
            ArrayList<Order> order = db.getOrderOfBook(bookname);
            System.out.println("Book\t\tUser\t\tPrice\t\tQty");
            if(order.isEmpty()){
                System.out.println("No order for "+bookname);
            }else{
                for(Order o:order){
                    System.out.println(o.toString3());
                }
            }

        }
        user.menu(db,user);
    }
}
