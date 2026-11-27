/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.siyafunda.lms;

/**
 *
 * @author enriq
 */
public class Member {// Member attributes
private String memberID;
private String fullName;
private String phoneNumber;
private int age;
private String category;
private double outstandingFees;

/**
- Constructor for creating a member.
  */
  public Member(String memberID, String fullName,
  String phoneNumber, int age, String category) {
  
  setMemberID(memberID);
  setFullName(fullName);
  setPhoneNumber(phoneNumber);
  setAge(age);
  setCategory(category);
  
  outstandingFees = 0.0;
  }
// Getter and setter for member ID
public String getMemberID() {
return memberID;
}

public void setMemberID(String memberID) {

    if (memberID == null || !memberID.trim().matches("SL-[0-9]{4}")) {
        throw new IllegalArgumentException(
                "Member ID must follow SL-0000 format.");
    }

    this.memberID = memberID.trim();
}

// Getter and setter for full name
public String getFullName() {
return fullName;
}

public void setFullName(String fullName) {
if (fullName == null || fullName.trim().isEmpty()) {
throw new IllegalArgumentException(
"Full name cannot be empty.");
}

this.fullName = fullName.trim();
}

// Getter and setter for phone number
public String getPhoneNumber() {
return phoneNumber;
}

public void setPhoneNumber(String phoneNumber) {

    if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
        throw new IllegalArgumentException(
                "Phone number must be 10 digits starting with 0.");
    }

    this.phoneNumber = phoneNumber;
}

// Getter and setter for age
public int getAge() {
return age;
}

public void setAge(int age) {
if (age < 0) {
throw new IllegalArgumentException(
"Age cannot be negative.");
}

this.age = age;
}

// Getter and setter for category
public String getCategory() {
return category;
}

public void setCategory(String category) {
if (category == null) {
throw new IllegalArgumentException(
"Category cannot be empty.");
}

String value = category.trim().toUpperCase();

if (!value.equals("ADULT") && !value.equals("JUNIOR")) {
throw new IllegalArgumentException(
"Category must be ADULT or JUNIOR.");
}

this.category = value;
}

// Returns the maximum number of loans
public int getMaximumLoans() {
if (category.equals("ADULT")) {
return 5;
} else {
return 3;
}
}

// Returns outstanding fees
public double getOutstandingFees() {
return outstandingFees;
}

// Adds outstanding fees
public void addOutstandingFees(double amount) {
if (amount < 0) {
throw new IllegalArgumentException(
"Fee cannot be negative.");
}

outstandingFees += amount;
}

// Allows a member to pay outstanding fees
public void payOutstandingFees(double amount) {
if (amount <= 0 || amount > outstandingFees + 0.001) {
throw new IllegalArgumentException(
"Invalid payment amount.");
}

outstandingFees -= amount;

if (outstandingFees < 0.001) {
outstandingFees = 0.0;
}
}

/**
- Displays member information.
  */
  @Override
  public String toString() {
  return "Member ID: " + memberID
  + "\nName: " + fullName
  + "\nPhone: " + phoneNumber
  + "\nAge: " + age
  + "\nCategory: " + category
  + "\nOutstanding Fees: R"
  + String.format("%.2f", outstandingFees);
  }
  }

    

