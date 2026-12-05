package com.library.model;
public class Book {
 private int id, quantity;
 private String title, author, category;
 public Book(int id,String title,String author,String category,int quantity){
  this.id=id;this.title=title;this.author=author;this.category=category;this.quantity=quantity;
 }
 public int getId(){return id;} public int getQuantity(){return quantity;}
 public String getTitle(){return title;} public String getAuthor(){return author;}
 public String getCategory(){return category;}
 public void setQuantity(int quantity){this.quantity=quantity;}
}
