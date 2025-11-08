package models;

import Database.Database;
import Operations.IOOperation;

public abstract class User {
    protected String name;
    protected String email;
    protected String phone;
    protected IOOperation[] operations;

    public User(){}

    public User(String name){
        this.name = name;

    }
    public User(String name, String email, String phone){
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    public String getName() {
        return this.name;
    }
    public String getEmail(){
        return this.email;

    }
    public String getPhone(){
        return this.phone;
    }

    public abstract void menu(Database db, User user);
    public abstract String toString();

}
