package com.example;

import javax.persistence.*;

@Entity
@Table(name="user")
public class User {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String Username;

   public User() {}

   public User(int id, String name) {
       this.id = id;
       this.Username = name;
   }

   public int getId() {
       return id;
   }

   public String getUsername() {
       return Username;
   }

    public void setId(int id) {
         this.id = id;
    }

   public void setUsername(String username) {
       this.Username = username ;
   }

}