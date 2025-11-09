package com.mycompany.library;

import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ALNAFFAR COMPANY
 */
public class User {
    private int uesrId;
    private String name;
    ArrayList <Book> borrowedBooks = new ArrayList<>();

    public User(int uesrId, String name) {
        this.uesrId = uesrId;
        this.name = name;
    }
    
    void borrowBook(Book book){
        this.borrowedBooks.add(book);
        book.setIsAvailable(false);
    }
    
    void returnBook(Book book){
       borrowedBooks.remove(book);
       book.setIsAvailable(true);
    }
    
    void showBorrowedBooks(){
        if(borrowedBooks.isEmpty()){
            System.out.println("You do not have any borrowed Books!");
        }else{
            System.out.println("Your borrowed books list:");
            for(Book book: borrowedBooks) {
               System.out.println(book.getTitle()+ "");
           }
        }    
    }

    public int getUesrId() {
        return uesrId;
    }

    public void setUesrId(int uesrId) {
        this.uesrId = uesrId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(ArrayList borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
    
    
}
