package Database;

import models.*;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Database {
    private ArrayList<User> users = new ArrayList<User>();
    private ArrayList<String> usernames = new ArrayList<String>();
    private ArrayList<Book> books= new ArrayList<Book>();
    private ArrayList<String> booknames = new ArrayList<String>();
    private ArrayList<Order> orders = new ArrayList<Order>();
    private ArrayList<Borrowing> borrowings = new ArrayList<Borrowing>();

    private File usersFile = new File("data/Users");
    private File booksFile = new File("data/Books");
    private File ordersFile = new File("data/Order");
    private File borrowingsFile = new File("data/Borrowings");

    public Database(){
        if(usersFile.exists()){
            getUsers();
        }
        if(booksFile.exists()){
            getBooks();
        }
        if(ordersFile.exists()){
            getOrders();
        }
        if(borrowingsFile.exists()){
            getBorrowings();
        }

        try {
            if (!usersFile.exists()) {
                if (usersFile.createNewFile()) {
                    System.out.println("File created: " + usersFile.getAbsolutePath());
                } else {
                    System.out.println("Failed to create file!");
                }
            }
        } catch (Exception e) {
            System.err.print(e.getMessage());
        }
        try {
            if (!booksFile.exists()) {
                if (booksFile.createNewFile()) {
                    System.out.println("File created: " + booksFile.getAbsolutePath());
                } else {
                    System.out.println("Failed to create file!");
                }
            }
        } catch (Exception e) {
            System.err.print(e.getMessage());
        }
        try {
            if (!ordersFile.exists()) {
                if (ordersFile.createNewFile()) {
                    System.out.println("File created: " + ordersFile.getAbsolutePath());
                } else {
                    System.out.println("Failed to create file!");
                }
            }
        } catch (Exception e) {
            System.err.print(e.getMessage());
        }
        try {
            if (!borrowingsFile.exists()) {
                if (borrowingsFile.createNewFile()) {
                    System.out.println("File created: " + borrowingsFile.getAbsolutePath());
                } else {
                    System.out.println("Failed to create file!");
                }
            }
        } catch (Exception e) {
            System.err.print(e.getMessage());
        }
    }




    public void addUser(User s){
        users.add(s);
        usernames.add(s.getName());
        saveUser();
    }

    public User login(String phone,String email){

        for(User s:users){
            if(s.getPhone().matches(phone) && s.getEmail().matches(email)){
                return s;
            }
        }

        return null;
    }
    public void addBook(Book book){
        books.add(book);
        booknames.add(book.getName());
        saveBook();
    }

    private void getUsers(){
        String text1 = "";
        try{
            BufferedReader br = new BufferedReader(new FileReader((usersFile)));
            String s1;
            while((s1 = br.readLine()) != null){
                text1 = text1 + s1;
            }
            br.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        if(!text1.isEmpty()){
            String[] a1 = text1.split("<NewUser/>");
            for(String s : a1){
                String[] a2 = s.split("<N/>");
                if(a2[3].equals("Admin")){
                    User user = new Admin(a2[0],a2[1],a2[2]);
                    users.add(user);
                    usernames.add(user.getName());

                }else{
                    User user = new NormalUser(a2[0],a2[1],a2[2]);
                    users.add(user);
                    usernames.add(user.getName());
                }
            }
        }
    }
    private void saveUser(){
        String text1 = "";
        for(User user : users){
            text1 = text1 + user.toString() + "<NewUser/>\n";
        }try{
            PrintWriter pw = new PrintWriter(usersFile);
            pw.print(text1);
            pw.close();

        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }

    private void saveBook(){
        String text1 = "";
        for(Book book : books){
            text1 = text1 + book.toString2() + "<NewBook/>\n";
        }try{
            PrintWriter pw = new PrintWriter(booksFile);
            pw.print(text1);
            pw.close();

        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }
    private void getBooks(){
        String text1 = "";
        try{
            BufferedReader br = new BufferedReader(new FileReader((booksFile)));
            String s1;
            while((s1 = br.readLine()) != null){
                text1 = text1 + s1;
            }

            br.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }

        if(!text1.isEmpty()){
            String[] a1 = text1.split("<NewBook/>");
            for(String s : a1){
                String[] a2 = s.split("<N/>");
                int qty = Integer.parseInt(a2[4]);
                double price = Double.parseDouble(a2[5]);
                int brw = Integer.parseInt(a2[6]);
                Book book = new Book(a2[0],a2[1],a2[2],a2[3],qty,price,brw);
                books.add(book);
                booknames.add(book.getName());
            }
        }
    }
    public ArrayList<Book> getAllBook(){
        return books;
    }
    public int getBookByName(String name){
        int ind = -1;
        for(Book b : books){
            if(b.getName().equals(name)){
                ind = books.indexOf(b);
                return ind;
            }
        }
        return ind;
    }
    public int getUserByName(String name){
        int ind = -1;
        for(User u : users){
            if(u.getName().equals(name)){
                ind = users.indexOf(u);
                return ind;
            }
        }
        return ind;
    }
    public void deleteBook(Book book){
        books.remove(book);
        saveBook();
        System.out.println("Book Deleted Successfully");
    }
    public void deleteAllData()  {
        if(usersFile.exists()) {
            try {
                usersFile.delete();
            } catch (Exception e) {
                System.err.print(e.getMessage());
            }
        }

        if(booksFile.exists()) {
            try {
                booksFile.delete();
            } catch (Exception e) {
                System.err.print(e.getMessage());
            }
        }
        if(borrowingsFile.exists()) {
            try {
                borrowingsFile.delete();
            } catch (Exception e) {
                System.err.print(e.getMessage());
            }
        }
        if(ordersFile.exists()) {
            try {
                ordersFile.delete();
            } catch (Exception e) {
                System.err.print(e.getMessage());
            }
        }
    }

    private void saveOrder(){
        String text1 = "";
        for(Order order:orders){
            text1 = text1 + order.toString2() + "<NewOrder/>\n";
        }try{
            PrintWriter pw = new PrintWriter(ordersFile);
            pw.print(text1);
            pw.close();

        } catch (Exception e) {
            System.err.println(e.toString());
        }
    }
    private void getOrders(){
        String text1 = "";
        try{
            BufferedReader br = new BufferedReader(new FileReader((ordersFile)));
            String s1;
            while((s1 = br.readLine()) != null){
                text1 = text1 + s1;
            }

            br.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }

        if(!text1.isEmpty()){
            String[] a1 = text1.split("<NewOrder/>");
            for(String s : a1){
                String[] a2 = s.split("<N/>");
                int qty= Integer.parseInt(a2[3]);
                double price=Double.parseDouble(a2[2]);
                Book book = books.get(getBookByName(a2[0]));
                User user = users.get(getUserByName(a2[1]));
                Order order = new Order(book,user,price,qty);
                orders.add(order);
            }
        }
    }

    public ArrayList<Order> getOrderOfBook(String b){
        ArrayList<Order> orderForBook =new ArrayList<>();
        for(Order o:orders){
            if(o.getBook().getName().equals(b)){
                orderForBook.add(o);
            }
        }
        return orderForBook;
    }
    public void addOrder(Order order){
        orders.add(order);
        saveBook();
        saveOrder();
    }
    private void saveBorrowings(){
        String text1 = "";
        for(Borrowing b:borrowings){
            text1 = text1 + b.toString2() + "<NewBorrow/>\n";
        }try{
            PrintWriter pw = new PrintWriter(borrowingsFile);
            pw.print(text1);
            pw.close();

        } catch (Exception e) {
            System.err.println(e.toString());
        }

    }
    private void getBorrowings(){
        String text1 = "";
        try{
            BufferedReader br = new BufferedReader(new FileReader((borrowingsFile)));
            String s1;
            while((s1 = br.readLine()) != null){
                text1 = text1 + s1;
            }

            br.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }

        if(!text1.isEmpty()){
            String[] a1 = text1.split("<NewBorrow/>");
            for(String s : a1){
                String[] a2 = s.split("<N/>");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate start = LocalDate.parse(a2[0],formatter);
                LocalDate finish = LocalDate.parse(a2[1],formatter);
                Book book = books.get(getBookByName(a2[3]));
                User user = users.get(getUserByName(a2[4]));
                Borrowing b = new Borrowing(start,finish,book,user);
                addBorrowings(b);
            }
        }
    }
    public void addBorrowings(Borrowing b){
        borrowings.add(b);
        saveBook();
        saveBorrowings();
    }
    public void returnBook(Book book,User user){
        Borrowing found = null;
        for(Borrowing b: borrowings){
            if(b.getBook().getName().equals(book.getName()) &&
                    b.getUser().getName().equals(user.getName())){
               found = b;
            }

        }
        if(found== null){
            System.out.println("Book does not exist");
        }else{
            borrowings.remove(found);
            saveBook();
            saveBorrowings();
        }

    }

    public ArrayList<Borrowing> getBorrowing() {
        return borrowings;
    }
}
