package models;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
public class Borrowing {
    private LocalDate start;
    private LocalDate finish;
    private int daysLeft;
    private Book book;
    private User user;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Borrowing(Book book, User user) {
        this.start = LocalDate.now();
        this.finish = this.start.plusDays(14);
        this.daysLeft = Period.between(this.start, this.finish).getDays();
        this.book = book;
        this.user = user;
    }

    public Borrowing(LocalDate start, LocalDate finish, Book book, User user) {
        this.start = start;
        this.finish = finish;
        this.daysLeft = Period.between(start, finish).getDays();
        this.book = book;
        this.user = user;
    }

    public String getStart() {
        return (start == null) ? "N/A" : formatter.format(start);
    }

    public String getFinish() {
        return (finish == null) ? "N/A" : formatter.format(finish);
    }

    public int getDaysLeft() {
        return Period.between(start, finish).getDays();
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Borrowing Time: " + getStart() +
                "\nExpiry Date: " + getFinish() +
                "\nDays Left: " + daysLeft;
    }

    public String toString2() {
        return getStart() + "<N/>" +
                getFinish() + "<N/>" +
                daysLeft + "<N/>" +
                book.getName() + "<N/>" +
                user.getName();
    }
}
