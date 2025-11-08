package Operations;

import Database.Database;
import models.Book;
import models.Order;
import models.User;

import java.util.ArrayList;

import static com.library.management.Main.sc;

public class PlaceOrder implements IOOperation{

    @Override
    public void oper(Database db, User user) {
        System.out.print("Enter book name: ");
        String bookName = sc.nextLine();
        ArrayList<Book> books = db.getAllBook();
        int indexBook = db.getBookByName(bookName);
        if(indexBook  == -1){
            System.out.print("Book doesn't exist");
        }else{
            Book book = books.get(indexBook);
            System.out.print("Enter Quantity:");
            int qty = sc.nextInt();
            sc.nextLine();
            if(qty<=book.getQty()){
                book.setQty(book.getQty()-qty);
                Order order = new Order(book,user,book.getPrice()*qty,qty);
                db.addOrder(order);

                System.out.print("Order placed Sucessfully:\n");

            }else{
                System.out.print("Enter quantity is more than available stock!");
            }

        }
        user.menu(db,user);

    }
}
