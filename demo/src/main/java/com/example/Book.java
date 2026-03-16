package com.example;

import javax.persistence.*;

@Entity
@Table(name="book")
public class Book {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String Bookname;
   private String author;
   private int DateOfPublication;

   public Book() {}

   public Book(int id, String bookname, String author, int dateOfPublication) {
       this.id = id;
       this.Bookname = bookname;
       this.author = author;
       this.DateOfPublication = dateOfPublication;
   }

   public int getId() {
       return id;
   }

   public String getBookname() {
       return Bookname  ;
   }

   public String getAuthor() {
       return author;
   }

   public int getDateOfPublication() {
       return DateOfPublication ;
   } 

    public void setId(int id) {
         this.id = id;
    }

   public void setBookname(String bookname) {
       this.Bookname = bookname;
   }

   public void setAuthor(String author) {
       this.author = author;
   }

   public void setDateOfPublication(int dateOfPublication) {
       this.DateOfPublication = dateOfPublication;  
   }

}