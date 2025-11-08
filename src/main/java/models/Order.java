package models;

public class Order {
    private Book book;
    private User user;
    private double price;
    private int qty;

    public Order(Book book, User user,double price, int qty){
        this.book = book;
        this.user=user;
        this.price = price;
        this.qty = qty;
    }

    public Book getBook() {
        return book;
    }

    public User getUser() {
        return user;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
    public String toString(){
        return "Book Name: "+ book.getName()+"\n"+
        "User Name: "+ user.getName()+"\n"+
        "Price: "+ String.valueOf(price)+"\n"+
        "Book Qty: "+ String.valueOf(qty);
    }
    public String toString2(){
        return book.getName()+"<N/>"+
                user.getName()+"<N/>"+
                String.valueOf(price)+"<N/>"
                + String.valueOf(qty);
    }
    public String toString3(){
        return book.getName()+"\t\t"+ user.getName()+"\t\t"
                + String.valueOf(price)+"\t\t"+String.valueOf(qty);
    }

}
