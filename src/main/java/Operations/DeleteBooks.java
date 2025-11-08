package Operations;

import Database.Database;
import models.Book;
import models.User;


import java.util.ArrayList;
import java.util.Scanner;

public class DeleteBooks implements  IOOperation{

    @Override
    public void oper(Database db, User user) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = db.getAllBook();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();
        Book found = new Book();
        for(Book book : books){
            if(book.getName().equals(name) && book.getAuthor().equals(author)){
                found = book;
                break;
            }
        }
        if(found == null){
            System.out.print("Book Not Found");
        }else{
            db.deleteBook(found);
        }
        user.menu(db,user);


    }
}
