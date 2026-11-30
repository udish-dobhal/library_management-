package com.in.Library_Management.Service.Admin;

import com.in.Library_Management.DTO.Admin.addBookByAdminRequestDTO;
import com.in.Library_Management.DTO.Admin.addBookByAdminResponseDTO;
import com.in.Library_Management.DTO.Admin.getAllStudentsInfoResponseDTO;
import com.in.Library_Management.DTO.getAllBooksResponseDTO;
import com.in.Library_Management.Dao.Admin.AdminDAO;
import com.in.Library_Management.Entity.Book;
import com.in.Library_Management.Entity.Student;
import com.in.Library_Management.Mapper.mapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {

    private final AdminDAO adminDao;
    public AdminService(AdminDAO adminDao){
        this.adminDao=adminDao;
    }

    public addBookByAdminResponseDTO addBookToLibrary(addBookByAdminRequestDTO adminReqDto){
       Book book =  mapper.mapAdminBookReqToEntity(adminReqDto);
       Book savedBook = adminDao.saveBook(book);
       return mapper.mapEntityToAdminBookResp(savedBook);
    }

    public List<getAllBooksResponseDTO> showBooks(){
        List<Book>allBooks = adminDao.getBooks();
        return mapper.mapEntityToRespBooks(allBooks);
    }

    public void deleteBook(Integer bookId) {
        adminDao.deleteBook(bookId);
    }

    public List<getAllStudentsInfoResponseDTO> getAllStudents() {

        List<Student> students = adminDao.getAllStudents();

        List<getAllStudentsInfoResponseDTO> responseList = new ArrayList<>();

        for (Student student : students) {
            responseList.add(mapper.mapStudentEntityToResponse(student));
        }

        return responseList;
    }


    public addBookByAdminResponseDTO updateBook(
            Integer bookId,
            addBookByAdminRequestDTO reqDto) {

        Book book = mapper.mapAdminBookReqToEntity(reqDto);

        int updatedRows = adminDao.updateBook(bookId, book);

        if (updatedRows == 0) {
            throw new RuntimeException("Book not found");
        }

        book.setB_Id(bookId);

        return mapper.mapEntityToAdminBookResp(book);
    }

}
