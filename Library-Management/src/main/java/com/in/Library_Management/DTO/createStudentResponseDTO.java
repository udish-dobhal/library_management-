package com.in.Library_Management.DTO;

import javax.xml.transform.sax.SAXResult;

public class createStudentResponseDTO {
    private Integer s_Id;
    private String name ;
    private String message;

    public Integer getS_Id() {
        return s_Id;
    }

    public void setS_Id(Integer s_Id) {
        this.s_Id = s_Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
