package com.in.Library_Management.Mapper;

import com.in.Library_Management.DTO.*;
import com.in.Library_Management.DTO.Admin.addBookByAdminRequestDTO;
import com.in.Library_Management.DTO.Admin.addBookByAdminResponseDTO;
import com.in.Library_Management.DTO.Admin.getAllStudentsInfoResponseDTO;
import com.in.Library_Management.Entity.Book;
import com.in.Library_Management.Entity.BookIssue;
import com.in.Library_Management.Entity.Student;

import java.util.ArrayList;
import java.util.List;

public class mapper {

    public static Student mapStudentReqToEntity(createStudentRequestDTO reqDTO) {
        Student student = new Student();
        student.setS_Name(reqDTO.getS_Name());
        student.setS_Age(reqDTO.getS_Age());
        student.setS_Email(reqDTO.getS_Email());
        student.setS_MobileNo(reqDTO.getS_MobileNo());

        return student;
    }

    public static createStudentResponseDTO mapEntityToStudentResp(Student student) {
        createStudentResponseDTO studentResponseDTO = new createStudentResponseDTO();
        studentResponseDTO.setS_Id(student.getS_Id());
        studentResponseDTO.setName(student.getS_Name());
        studentResponseDTO.setMessage(student.getS_Name() + " Register Successfully");
        return studentResponseDTO;
    }

    public static List<getAllBooksResponseDTO> mapEntityToRespBooks(List<Book> book) {
        List<getAllBooksResponseDTO> respDTOList = new ArrayList<>();
        for (Book book1 : book) {
            getAllBooksResponseDTO respDTO = new getAllBooksResponseDTO();
            respDTO.setB_Id(book1.getB_Id());
            respDTO.setB_Id(book1.getB_Id());
            respDTO.setB_Name(book1.getB_Name());
            respDTO.setB_Author(book1.getB_Author());
            respDTO.setB_Isbn(book1.getB_Isbn());
            respDTO.setB_Copies(book1.getB_Copies());
            respDTO.setB_AvailableCopies(book1.getB_AvailableCopies());

            respDTOList.add(respDTO);
        }
        return respDTOList;
    }

    public static BookIssue mapBookReqToEntity(selectBookByIdRequestDTO reqDTO) {
        BookIssue issuedBook = new BookIssue();
        Book book = new Book();
        book.setB_Id(reqDTO.getBook_Id());

        Student student = new Student();
        student.setS_Id(reqDTO.getStudent_Id());

        issuedBook.setB_id(book);
        issuedBook.setS_id(student);

        return issuedBook;
    }

    public static Book mapAdminBookReqToEntity(addBookByAdminRequestDTO adminReqDto){
        Book book = new Book();
        book.setB_Name(adminReqDto.getB_Name());
        book.setB_Author(adminReqDto.getB_Author());
        book.setB_Isbn(adminReqDto.getB_Isbn());
        book.setB_Copies(adminReqDto.getB_Copies());
        book.setB_Price(adminReqDto.getB_Price());
        book.setB_AvailableCopies(adminReqDto.getB_AvailableCopies());
        return book;
    }

    public static addBookByAdminResponseDTO mapEntityToAdminBookResp(Book savedBook){
        addBookByAdminResponseDTO addDto = new addBookByAdminResponseDTO();
//        addDto.setB_Id(savedBook.getB_Id());
        addDto.setB_Name(savedBook.getB_Name());
        addDto.setB_Author(savedBook.getB_Author());
        addDto.setB_Isbn(savedBook.getB_Isbn());
        addDto.setB_Price(savedBook.getB_Price());
        addDto.setB_Copies(savedBook.getB_Copies());
        addDto.setB_AvailableCopies(savedBook.getB_AvailableCopies());
        return addDto;
    }

    public static getAllStudentsInfoResponseDTO mapStudentEntityToResponse(Student student) {

        getAllStudentsInfoResponseDTO responseDTO = new getAllStudentsInfoResponseDTO();

        responseDTO.setS_Id(student.getS_Id());
        responseDTO.setS_Name(student.getS_Name());
        responseDTO.setS_Email(student.getS_Email());
        responseDTO.setS_Age(student.getS_Age());
        responseDTO.setS_MobileNo(student.getS_MobileNo());

        return responseDTO;
    }

    public static selectBookByIdResponseDTO mapBookIssueToResponse(
            BookIssue issueBook) {

        selectBookByIdResponseDTO responseDTO =
                new selectBookByIdResponseDTO();

        responseDTO.setMessage("Book issued successfully");

        responseDTO.setBook_Id(
                issueBook.getB_id().getB_Id()
        );

        responseDTO.setBook_Name(
                issueBook.getB_id().getB_Name()
        );

        responseDTO.setBook_Author(
                issueBook.getB_id().getB_Author()
        );

        responseDTO.setIssuedAt(issueBook.getIssuedAt());

        responseDTO.setStatus(issueBook.getStatus());

        return responseDTO;
    }

}
