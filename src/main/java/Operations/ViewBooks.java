package Operations;

import Database.Database;
import models.Book;
import models.User;

import java.util.ArrayList;
import java.util.Scanner;

public class ViewBooks implements IOOperation{

    @Override
    public void oper(Database db, User user) {
        ArrayList<Book> books = db.getAllBook();

        System.out.print("Name"+"\t\t"+"Author"+"\t\t"+"Publisher"+"\t\t"+"Address"+"\t\t"+
                "Qty"+"\t\t"+"Price"+"\t\t"+"Borrowing Copies");

        for (Book book : books){
            System.out.println(book.getName()+"\t\t"+book.getAuthor()+"\t\t"+book.getPublisher()+"\t\t"
                    +book.getAddress()+"\t\t"+book.getQty()+"\t\t"+book.getPrice()+
                    "\t\t" +book.getBrwcopies());

        }
        user.menu(db,user);
    }
}
