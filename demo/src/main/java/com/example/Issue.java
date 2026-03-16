package com.example;

import javax.persistence.*;

@Entity
@Table(name="issue")
public class Issue {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int issueid;
   private int bookid;
   private int userid;
   private int DateOfIssue;

   public Issue() {}

   public Issue(int issueid, int bookid, int userid, int dateOfIssue) {
       this.issueid = issueid;
       this.bookid = bookid;
       this.userid = userid;
       this.DateOfIssue = dateOfIssue;
   }

   public int getIssueid() {
       return issueid;
   }

   public int getBookid() {
       return bookid;
   }

   public int getUserid() {
       return userid;
   }

   public int getDateOfIssue() {
       return DateOfIssue;
   }

   public void setIssueid(int issueid) {
       this.issueid = issueid;
   }

   public void setBookid(int bookid) {
       this.bookid = bookid;
   }

   public void setUserid(int userid) {
       this.userid = userid;
   }

   public void setDateOfIssue(int dateOfIssue) {
       this.DateOfIssue = dateOfIssue;
   }
}
