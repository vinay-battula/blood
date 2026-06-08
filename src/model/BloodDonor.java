package model;

import java.time.LocalDateTime;

public class BloodDonor {
    private int id;
    private String name;
    private int age;
    private String bloodType;
    private String phone;
    private String address;
    private LocalDateTime registrationDate;

    public BloodDonor(int id, String name, int age, String bloodType, String phone, String address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.bloodType = bloodType;
        this.phone = phone;
        this.address = address;
    }

    public BloodDonor(String name, int age, String bloodType, String phone, String address) {
        this.name = name;
        this.age = age;
        this.bloodType = bloodType;
        this.phone = phone;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + 
               " | Blood: " + bloodType + " | Phone: " + phone + " | Address: " + address;
    }
}
