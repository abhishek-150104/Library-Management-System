package Operations;

import Database.Database;
import models.User;

import static com.library.management.Main.sc;

public class DeleteAllData implements  IOOperation{

    @Override
    public void oper(Database db, User user) {

        System.out.print("Are you want that you want to delete all data?\n"
        + "1.Continue\n2.Main Menu\n");
        int n = sc.nextInt();
        if(n == 1)db.deleteAllData();
        else user.menu(db,user);

    }
}
