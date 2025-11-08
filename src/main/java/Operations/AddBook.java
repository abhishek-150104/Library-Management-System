package Operations;

import Database.Database;
import models.Book;
import models.User;

import java.util.Scanner;

public class AddBook implements IOOperation{

    @Override
    public void oper(Database db, User user) {
        Scanner sc = new Scanner(System.in);
        Book book = new Book();
        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        if(db.getBookByName(name)!=-1){
            System.out.print("Book Already Exist!\n");
        }else{
            book.setName(name);
            System.out.print("Enter Book Author: ");
            book.setAuthor(sc.nextLine());
            System.out.print("Enter Book Publisher: ");
            book.setPublisher(sc.nextLine());
            System.out.print("Enter Book Address: ");
            book.setAddress(sc.nextLine());
            System.out.print("Enter Book Qty: ");
            book.setQty(sc.nextInt());
            System.out.print("Enter Book Price: ");
            book.setPrice(sc.nextDouble());
            System.out.print("Enter Borrowing Copies: ");
            book.setBrwcopies(sc.nextInt());
            db.addBook(book);
            System.out.println("Book Added Successfully");
        }

        user.menu(db,user);


    }
}
