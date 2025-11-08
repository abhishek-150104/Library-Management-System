package Operations;

import Database.Database;
import models.Book;
import models.User;

import java.util.ArrayList;
import java.util.Scanner;

public class Search implements IOOperation{
    Scanner sc = new Scanner(System.in);
    @Override
    public void oper(Database db, User user) {

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Book Author: ");
        String author = sc.nextLine();
        ArrayList<Book> books = db.getAllBook();
        Book found = null;
        for(Book book : books){
            if(book.getName().equals(name) && book.getAuthor().equals(author)){
                found = book;
                break;
            }
        }
        if(found == null){
            System.out.println("Book Not Found!");
        }else{

            System.out.println(found.toString());
        }
        user.menu(db,user);
    }
}
