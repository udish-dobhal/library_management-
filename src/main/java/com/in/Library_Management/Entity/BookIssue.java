package com.in.Library_Management.Entity;

import java.time.LocalDateTime;

public class BookIssue {

    private Book b_id;
    private Student s_id;
    private LocalDateTime issuedAt;
    private LocalDateTime returnAt;
    private String status;

    public Book getB_id() {
        return b_id;
    }

    public void setB_id(Book b_id) {
        this.b_id = b_id;
    }

    public Student getS_id() {
        return s_id;
    }

    public void setS_id(Student s_id) {
        this.s_id = s_id;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public void setIssuedAt(LocalDateTime issuedAt) {
        this.issuedAt = issuedAt;
    }

    public LocalDateTime getReturnAt() {
        return returnAt;
    }

    public void setReturnAt(LocalDateTime returnAt) {
        this.returnAt = returnAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
