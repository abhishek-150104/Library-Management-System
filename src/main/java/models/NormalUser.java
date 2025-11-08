package models;

import Database.Database;
import Operations.*;

import static com.library.management.Main.sc;

public class NormalUser extends User{
    public NormalUser(String name,String email, String phone){
        super(name, email,phone);
        this.operations = new IOOperation[]{
                new ViewBooks(),
                new Search(),
                new PlaceOrder(),
                new BorrowBook(),
                new CalculateFine(),
                new ReturnBook(),
                new Exit(),

        };
    }

    @Override
    public void menu(Database db, User user) {
        System.out.println("1. View Books");
        System.out.println("2. Search");
        System.out.println("3. Place Order");
        System.out.println("4. Borrow Book");
        System.out.println("5. Calculate Fine");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");

        int n = sc.nextInt();
        sc.nextLine();

        user.operations[n-1].oper(db,user);
    }
    public String toString() {

        String text = name + "<N/>" + email + "<N/>" + phone + "<N/>" + "NormalUser";
        return text;
    }
}
