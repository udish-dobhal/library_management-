package com.in.Library_Management.DTO;

public class createStudentRequestDTO {

    private String s_Name;
    private String s_Email;
    private Integer s_Age;
    private String s_MobileNo;

    public String getS_Name() {
        return s_Name;
    }

    public void setS_Name(String s_Name) {
        this.s_Name = s_Name;
    }

    public String getS_Email() {
        return s_Email;
    }

    public void setS_Email(String s_Email) {
        this.s_Email = s_Email;
    }

    public Integer getS_Age() {
        return s_Age;
    }

    public void setS_Age(Integer s_Age) {
        this.s_Age = s_Age;
    }

    public String getS_MobileNo() {
        return s_MobileNo;
    }

    public void setS_MobileNo(String s_MobileNo) {
        this.s_MobileNo = s_MobileNo;
    }
}
