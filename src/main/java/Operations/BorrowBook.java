package Operations;

import Database.Database;
import models.Borrowing;
import models.User;
import models.Book;

import java.util.ArrayList;

import static com.library.management.Main.sc;

public class BorrowBook implements  IOOperation{

    @Override
    public void oper(Database db, User user) {
        System.out.print("Enter Book Name: ");
        String bookname = sc.next();
        int i = db.getBookByName(bookname);

        if(i>-1){
            ArrayList<Book> books= db.getAllBook();
            Book book = books.get(db.getBookByName(bookname));
            if(book.getBrwcopies()>1){
                Borrowing borrowing = new Borrowing(book,user);
                book.setBrwcopies(book.getBrwcopies()-1);
                db.addBorrowings(borrowing);
                System.out.println("You must return book before 14 days from now.\n"+
                        "Expiry Date: "+borrowing.getFinish());
            }else{
                System.out.println("No books left up lend.");
            }
        }else{
            System.out.println("Book doesn't exist!");
        }
        user.menu(db,user);

    }
}
