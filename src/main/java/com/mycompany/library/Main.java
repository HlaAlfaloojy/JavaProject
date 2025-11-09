/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.library;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

/**
 *
 * @author ALNAFFAR COMPANY
 */
public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        User Hla = new User(1,"Hla");
        library.registerUser(Hla);
        
        
        while(true){
            System.out.println("---Library Menu---");
            System.out.println("1. Add Book.\n2. Show Books.\n3. Borrow Book.\n4. Return Book.\n5. Show My Books.\n6. Exit.");
            System.out.println("choose 1, 2, 3, 4, 5, 6");
            Scanner in = new Scanner(System.in);
            int choice =6;
            try{
               choice = in.nextInt();
               in.nextLine();
            }
            catch(InputMismatchException e){
                System.out.println(e);
            }
            switch(choice){
                case 1: 
                    try{
                       System.out.println("Enter the informations of the book//\nTitle: ");
                       String title = in.nextLine();
                       System.out.println("Author:");
                       String author = in.nextLine();
                       System.out.println("Isbn:");
                       int Isbn = in.nextInt();
                       Book book = new Book(title, author, Isbn, true);
                       library.addBook(book);
                    }catch(InputMismatchException e){
                         System.out.println(e);
                    }
                    break;                    
                case 2:
                    library.showBooks();
                    break;                    
                case 3:
                   try{
                    System.out.println("Borrow book by (1)Title (2)Isbn, choose 1 or 2:");
                    int num = in.nextInt();
                    in.nextLine();
                    if(num == 1){
                        System.out.println("Enter the title of the book:");
                        String thisTitle = in.nextLine();
                        Book borrowedBook = library.findBook(thisTitle);
                        if(library.books.contains(borrowedBook)){
                            Hla.borrowBook(borrowedBook);
                            System.out.println("The book is added to your borrowed books list.");
                        }    
                        else{
                            System.out.println("The book is not found!");
                        }
                    }
                    if(num == 2){
                        System.out.println("Enter the Isbn of the book:");
                        int thisIsbn = in.nextInt();
                        in.nextLine();
                        Book borrowedBook = library.findBook(thisIsbn);
                        if(library.books.contains(borrowedBook)){
                            Hla.borrowBook(borrowedBook);
                            System.out.println("The book has been added to your borrowed books list.");
                        }
                        else{
                            System.out.println("The book is not found!");
                        }
                    }
                   }catch(InputMismatchException e){
                        System.out.println(e);                   
                   }
                    break;                    
                case 4:
                    try{System.out.println("Enter the (1)Title or (2)Isbn of the book, choose 1 or 2");
                    int n = in.nextInt();
                    in.nextLine();
                    Iterator <Book> it = Hla.borrowedBooks.iterator();
                    if (n == 1){
                        System.out.println("Enter the title:");
                        String theTitle = in.nextLine();
                        while(it.hasNext()){
                            Book b = it.next();
                            if(b.getTitle().equals(theTitle)){
                                it.remove();
                                b.setIsAvailable(true);
                                System.out.println("The book has been returned.");
                            }else{
                                System.out.println("You did not borrow this book!");
                            }
                        }
                    }
                    if (n == 2){
                        System.out.println("Enter the Isbn:");
                        int theIsbn = in.nextInt();
                        in.nextLine();
                        while(it.hasNext()){
                            Book b = it.next();
                            if(b.getIsbn() == theIsbn){
                                it.remove();
                                b.setIsAvailable(true);
                                System.out.println("The book has been returned.");
                            }else{
                                System.out.println("You did not borrow this book!");
                            }
                        }                        
                    }
                    }catch(InputMismatchException e){
                          System.out.println(e);                    
                    }
                    break;                    
                case 5:                    
                    Hla.showBorrowedBooks();
                    break;                    
                case 6:
                    return;                    
            }
        }
    }
}
