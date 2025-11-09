package com.mycompany.library;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ALNAFFAR COMPANY
 */
public class Book {
    private String title;
    private String author;
    private int Isbn;
    private boolean isAvailable;

    public Book(String title, String author, int Isbn, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.Isbn = Isbn;
        this.isAvailable = isAvailable;
    }
    
    
    
    void printBookInformation(){
         System.out.print(this.title+ " book, the author is: " +this.author+", the Isbn is: "+this.Isbn+", ");
         if(isAvailable){
             System.out.println("is available.");
         }else{
             System.out.println("is not available.");
         }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getIsbn() {
        return Isbn;
    }

    public void setIsbn(int Isbn) {
        this.Isbn = Isbn;
    }

    public boolean isIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    
    
    
}
