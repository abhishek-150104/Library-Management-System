package models;

import Database.Database;
import Operations.*;

import java.util.Scanner;

public class Admin extends User {

    public Admin(String name, String email, String phone) {
        super(name, email, phone);
        this.operations = new IOOperation[]{
                new ViewBooks(),
                new AddBook(),
                new DeleteBooks(),
                new Search(),
                new DeleteAllData(),
                new ViewOrders(),
                new Exit(),

        };
    }

    @Override
    public void menu(Database db, User user) {
        System.out.println("1. View Books");
        System.out.println("2. Add Books");
        System.out.println("3. Delete Books");
        System.out.println("4. Search");
        System.out.println("5. Delete all data");
        System.out.println("6. View Orders");
//        System.out.println("7. Delete User");
        System.out.println("7. Exit ");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        this.operations[n - 1].oper(db, user);

    }

    public String toString() {

        String text = name + "<N/>" + email + "<N/>" + phone + "<N/>" + "Admin";
        return text;
    }
}

