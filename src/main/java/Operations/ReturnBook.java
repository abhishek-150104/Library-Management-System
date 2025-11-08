package Operations;

import Database.Database;
import models.Book;
import models.Borrowing;
import models.User;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

import static com.library.management.Main.sc;

public class ReturnBook implements IOOperation{
    @Override
    public void oper(Database db, User user) {
        System.out.print("Enter Book Name: ");
        String bookname = sc.nextLine();
        ArrayList<Borrowing> borrowing = db.getBorrowing();
        for(Borrowing b:borrowing){
            if(b.getBook().getName().equals(bookname) &&
                    b.getUser().getName().equals(user.getName())){
                if(b.getDaysLeft()<0){
                    LocalDate finishDate = LocalDate.parse(b.getFinish());
                    long days = Math.abs(ChronoUnit.DAYS.between(finishDate, LocalDate.now()));

                    System.out.println("You are late!"+"You have to pay fine of: "+
                            Math.abs(days*50));
                }else{
                    System.out.println("You dont have any fine");
                }
                b.getBook().setBrwcopies(b.getBook().getBrwcopies()+1);
                db.returnBook(b.getBook(),user);
                break;
            }
        }
        user.menu(db,user);

    }
}
