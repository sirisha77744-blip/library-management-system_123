package com.library.store;

import com.library.model.*;
import java.time.LocalDate;
import java.util.*;

public class LibraryStore {
 private static final List<Book> books = new ArrayList<>();
 private static final List<Member> members = new ArrayList<>();
 private static final List<IssueRecord> issues = new ArrayList<>();
 private static int bookSeq=1, memberSeq=1, issueSeq=1;
 static {
  books.add(new Book(bookSeq++,"Wings of Fire","A. P. J. Abdul Kalam","Biography",5));
  books.add(new Book(bookSeq++,"The Alchemist","Paulo Coelho","Fiction",3));
 }
 public static synchronized List<Book> books(){return new ArrayList<>(books);}
 public static synchronized List<Member> members(){return new ArrayList<>(members);}
 public static synchronized List<IssueRecord> issues(){return new ArrayList<>(issues);}
 public static synchronized void addBook(String t,String a,String c,int q){books.add(new Book(bookSeq++,t,a,c,q));}
 public static synchronized void deleteBook(int id){books.removeIf(b->b.getId()==id);}
 public static synchronized void addMember(String n,String e,String p){members.add(new Member(memberSeq++,n,e,p));}
 public static synchronized void deleteMember(int id){members.removeIf(m->m.getId()==id);}
 public static synchronized void issue(int bookId,int memberId,String issueDate,String dueDate){
  Book b=books.stream().filter(x->x.getId()==bookId).findFirst().orElse(null);
  boolean memberExists=members.stream().anyMatch(m->m.getId()==memberId);
  if(b==null)throw new IllegalArgumentException("Book ID not found.");
  if(!memberExists)throw new IllegalArgumentException("Member ID not found.");
  if(b.getQuantity()<1)throw new IllegalArgumentException("No copies available.");
  if(LocalDate.parse(dueDate).isBefore(LocalDate.parse(issueDate)))throw new IllegalArgumentException("Due date cannot be before issue date.");
  b.setQuantity(b.getQuantity()-1);
  issues.add(new IssueRecord(issueSeq++,bookId,memberId,issueDate,dueDate));
 }
 public static synchronized void returnBook(int id){
  IssueRecord r=issues.stream().filter(x->x.getId()==id && "ISSUED".equals(x.getStatus())).findFirst().orElse(null);
  if(r==null)throw new IllegalArgumentException("Active issue record not found.");
  Book b=books.stream().filter(x->x.getId()==r.getBookId()).findFirst().orElse(null);
  if(b!=null)b.setQuantity(b.getQuantity()+1);
  r.markReturned(LocalDate.now().toString());
 }
 public static synchronized String bookTitle(int id){return books.stream().filter(b->b.getId()==id).map(Book::getTitle).findFirst().orElse("Deleted book");}
 public static synchronized String memberName(int id){return members.stream().filter(m->m.getId()==id).map(Member::getName).findFirst().orElse("Deleted member");}
}
