// User.java
package com.example.college.model;

public class User {
    private String username;

    private String email;
//    private String password;
    private String phone;
    private String age;
    private String address;

    public User(String username, String email, String phone, String age, String address) {
        this.username = username;
        this.email = email;
//        this.password = password;
        this.phone = phone;
        this.age = age;
        this.address = address;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

//    public String getPassword() {
//        return password;
//    }


    public String getPhone() {
        return phone;
    }

    public String getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }
}
