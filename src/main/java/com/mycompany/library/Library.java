/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.library;

import java.util.ArrayList;

/**
 *
 * @author ALNAFFAR COMPANY
 */
public class Library {
    ArrayList <User> users =  new ArrayList();
    ArrayList <Book> books =  new ArrayList();
    
    void addBook(Book book){
        if(!books.contains(book))
           books.add(book);
        else{
           System.out.println("The book is already found.");
        }
    }
    
    void deleteBook(Book book){
        if(books.contains(book))
           books.remove(book);
        else{
            System.out.println("Book is not found.");
        }
    }
    
    void showBooks(){
        if(books != null && !books.isEmpty()){
            for(Book book: books) {
               book.printBookInformation();
            }  
        }else{
            System.out.println("Book list is empty.");
        }
    }
    
    Book findBook(String name){
        for(Book book: books){
           if(book.getTitle().equals(name)){
              return book;
           }
        }
        System.out.println("Book is not found.");
        return null;       
    }
    
    Book findBook(int Isbn){
        for(Book book: books){
           if(book.getIsbn() == Isbn){
              return book;
           }
        }
        System.out.println("Book is not found.");
        return null;
    }
    
    void registerUser(User user){
       users.add(user);
    }
}
