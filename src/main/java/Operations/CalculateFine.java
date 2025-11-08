package Operations;

import Database.Database;
import models.Borrowing;
import models.User;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

import static com.library.management.Main.sc;

public class CalculateFine implements IOOperation{

    @Override
    public void oper(Database db, User user) {

        System.out.print("Enter Book name:");
        String bookname = sc.nextLine();
        ArrayList<Borrowing> borrowings = db.getBorrowing();
        for(Borrowing b:borrowings){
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
            }else{
                System.out.println("Book Not found");
            }
            user.menu(db,user);
        }

    }
}
