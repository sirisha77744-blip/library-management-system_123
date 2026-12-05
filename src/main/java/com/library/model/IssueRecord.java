package com.library.model;
public class IssueRecord {
 private int id,bookId,memberId; private String issueDate,dueDate,returnDate,status;
 public IssueRecord(int id,int bookId,int memberId,String issueDate,String dueDate){
  this.id=id;this.bookId=bookId;this.memberId=memberId;this.issueDate=issueDate;this.dueDate=dueDate;this.status="ISSUED";
 }
 public int getId(){return id;} public int getBookId(){return bookId;} public int getMemberId(){return memberId;}
 public String getIssueDate(){return issueDate;} public String getDueDate(){return dueDate;}
 public String getReturnDate(){return returnDate;} public String getStatus(){return status;}
 public void markReturned(String date){status="RETURNED";returnDate=date;}
}
