package Operations;

import Database.Database;
import models.Admin;
import models.NormalUser;
import models.User;


import static com.library.management.Main.sc;


public class Exit implements IOOperation {


    Database db ;
    User user;
    @Override
    public void oper(Database db, User user) {
        this.db =db ;
        this.user = user;
        System.out.print("Are you want that you want to Exit?\n"
                + "1.Continue\n2.Main Menu\n");
        int n = sc.nextInt();
        if (n == 1) {
//            System.out.println("Exiting... Goodbye!");
//            System.exit(0);


            System.out.println("0. Exit");
            System.out.println("1. Login");
            System.out.println("2. New User");
            System.out.print("Enter your choice: ");

            int num = sc.nextInt();
            switch (num) {
                case 1:
                    login();
                    break;
                case 2:
                    newUser();
                    break;
                case 0:
                    System.out.println("Thanks You!");
                    break;
                default:
                    System.out.println("Error! Please Enter A Valid Intput");

            }
        } else {
            user.menu(db, user);
        }
    }
    private void login(){
        System.out.print("Enter Phone Number:");
        String phone =  sc.next();
        System.out.print("Enter Email:");
        String email = sc.next();
        User s = db.login(phone,email);
        if(s == null){
            System.out.println("404! User Not Found!");
            return;
        }
        System.out.println("Welcome "+ s.getName()+" !");
        s.menu(db,s);

    }
    private void newUser(){
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Phone Number: ");
        String phone =  sc.next();
        System.out.print("Enter Email: ");
        String email = sc.next();
        System.out.println("1.Admin \n2.Normal User");
        int n2 = sc.nextInt();
        if(n2 == 1){
            User admin = new Admin(name,email,phone);
            db.addUser(admin);
        }else{
            User normaluser = new NormalUser(name,email,phone);
            db.addUser(normaluser);
        }
        System.out.println("Account Created Successfully");

    }
}
