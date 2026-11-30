package com.in.Library_Management.DTO.Admin;

public class addBookByAdminResponseDTO {
//    private Integer b_Id;
    private String b_Name;
    private String b_Author;
    private String b_Isbn;
    private Integer b_Price;
    private Integer b_Copies;
    private Integer b_AvailableCopies;
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

//    public Integer getB_Id() {
//        return b_Id;
//    }
//
//    public void setB_Id(Integer b_Id) {
//        this.b_Id = b_Id;
//    }

    public String getB_Name() {
        return b_Name;
    }

    public void setB_Name(String b_Name) {
        this.b_Name = b_Name;
    }

    public String getB_Author() {
        return b_Author;
    }

    public void setB_Author(String b_Author) {
        this.b_Author = b_Author;
    }

    public String getB_Isbn() {
        return b_Isbn;
    }

    public void setB_Isbn(String b_Isbn) {
        this.b_Isbn = b_Isbn;
    }

    public Integer getB_Price() {
        return b_Price;
    }

    public void setB_Price(Integer b_Price) {
        this.b_Price = b_Price;
    }

    public Integer getB_Copies() {
        return b_Copies;
    }

    public void setB_Copies(Integer b_Copies) {
        this.b_Copies = b_Copies;
    }

    public Integer getB_AvailableCopies() {
        return b_AvailableCopies;
    }

    public void setB_AvailableCopies(Integer b_AvailableCopies) {
        this.b_AvailableCopies = b_AvailableCopies;
    }
}
