package com.library.management;

import Database.Database;
import models.Admin;
import models.NormalUser;
import models.User;

import java.util.Scanner;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Scanner sc = new Scanner(System.in);
    static Database db = new Database();
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Welcome to Library Management System!");
        int num;
        do{
            System.out.println("0. Exit");
            System.out.println("1. Login");
            System.out.println("2. New User");
            System.out.print("Enter your choice: ");

            num = sc.nextInt();
            switch(num){
                case 1:login(); break;
                case 2:newUser(); break;
                case 0:System.out.println("Thanks You!");break;
                default:System.out.println("Error! Please Enter A Valid Intput");

            }

        }while(num!=0);
    }
    private static void login(){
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
    private static void newUser(){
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