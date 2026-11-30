package com.in.Library_Management.DTO;

public class selectBookByIdRequestDTO {

    private Integer book_Id;
    private Integer student_Id;

    public Integer getBook_Id() {
        return book_Id;
    }

    public void setBook_Id(Integer book_Id) {
        this.book_Id = book_Id;
    }

    public Integer getStudent_Id() {
        return student_Id;
    }

    public void setStudent_Id(Integer student_Id) {
        this.student_Id = student_Id;
    }
}
