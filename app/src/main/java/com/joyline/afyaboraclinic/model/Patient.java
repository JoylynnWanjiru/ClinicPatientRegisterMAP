package com.joyline.afyaboraclinic.model;

public class Patient {
    private String patientId, fullName, gender, phone, ward;
    private int age;
    private boolean admitted;
    public Patient() { }
    public Patient(String patientId, String fullName, String gender, int age, String phone, String ward, boolean admitted) { this.patientId=patientId; this.fullName=fullName; this.gender=gender; this.age=age; this.phone=phone; this.ward=ward; this.admitted=admitted; }
    public String getPatientId(){return patientId;} public void setPatientId(String v){patientId=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getGender(){return gender;} public void setGender(String v){gender=v;}
    public int getAge(){return age;} public void setAge(int v){age=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getWard(){return ward;} public void setWard(String v){ward=v;}
    public boolean isAdmitted(){return admitted;} public void setAdmitted(boolean v){admitted=v;}
}
