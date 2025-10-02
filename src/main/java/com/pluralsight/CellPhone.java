package com.pluralsight;

 class CellPhone {
     private int serialNumber;
     private String model;
     private String carrier;
     private String phoneNumber;
     private String owner;


     //  adding a Parameterless constructor with default values
     public CellPhone() {
         serialNumber = 0;
         model = "";
         carrier = "";
         phoneNumber = "";
         owner = "";
     }
         public CellPhone(int serialNumber, String model, String carrier, String phoneNumber, String owner){
             this.serialNumber = serialNumber;
             this.model = model;
             this.carrier = carrier ;
             this.phoneNumber = phoneNumber;
             this.owner = owner;
     }

     // Getting a getter method
     public int getSerialNumber() {
         return serialNumber;
     }

     public String getModel() {
         return model;
     }

     public String getCarrier() {
         return carrier;
     }

     public String getPhoneNumber() {
         return phoneNumber;
     }

     public String getOwner() {
         return owner;
     }

     // Setter methods
     public void setSerialNumber(int newserialNumber) {
         this.serialNumber = newserialNumber;
     }

     public void setModel(String model) {
         this.model = model;
     }

     public void setCarrier(String carrier) {
         this.carrier = carrier;
     }

     public void setPhoneNumber(String phoneNumber) {
         this.phoneNumber = phoneNumber;
     }

     public void setOwner(String owner) {
         this.owner = owner;


     }

     public void dial(String phoneNumberToCall) {
         System.out.println(owner + "phone(" + phoneNumber + ") is calling " + phoneNumber);
         System.out.println("ring!");
         System.out.println("ring!");
         System.out.println("ring!");


     } public void dial(CellPhone phone){
         dial(phone.getPhoneNumber());



     }

 }