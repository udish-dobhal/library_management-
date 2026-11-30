//package com.in.Library_Management.Service.Book;
//
//import com.in.Library_Management.DTO.getAllBooksResponseDTO;
//import com.in.Library_Management.DTO.selectBookByIdRequestDTO;
//import com.in.Library_Management.DTO.selectBookByIdResponseDTO;
//import com.in.Library_Management.Dao.Book.BookDAO;
//import com.in.Library_Management.Entity.Book;
//import com.in.Library_Management.Entity.BookIssue;
//import com.in.Library_Management.Mapper.mapper;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class BookService {
//
//    private final BookDAO bookDao;
//    public BookService(BookDAO bookDao){
//        this.bookDao=bookDao;
//    }
//
//    public List<getAllBooksResponseDTO> addBooks(){
//        List<Book>allBooks = bookDao.getBooks();
//        return mapper.mapEntityToRespBooks(allBooks);
//    }
//
//}

package com.in.Library_Management.Service.Book;

import com.in.Library_Management.DTO.getAllBooksResponseDTO;
import com.in.Library_Management.DTO.myBooksResponseDTO;
import com.in.Library_Management.DTO.selectBookByIdRequestDTO;
import com.in.Library_Management.DTO.selectBookByIdResponseDTO;
import com.in.Library_Management.Dao.Book.BookDAO;
import com.in.Library_Management.Entity.Book;
import com.in.Library_Management.Entity.BookIssue;
import com.in.Library_Management.Mapper.mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookService {

    private final BookDAO bookDao;

    public BookService(BookDAO bookDao) {
        this.bookDao = bookDao;
    }

    public List<getAllBooksResponseDTO> addBooks() {

        List<Book> allBooks = bookDao.getBooks();

        return mapper.mapEntityToRespBooks(allBooks);
    }

    @Transactional
    public selectBookByIdResponseDTO selectBook(
            selectBookByIdRequestDTO reqDto) {

        // Convert request DTO into BookIssue entity.
        BookIssue issueBook = mapper.mapBookReqToEntity(reqDto);

        // Set issue date and status.
        issueBook.setIssuedAt(LocalDateTime.now());
        issueBook.setStatus("ISSUED");

        // Save issue record and decrease available copies.
        boolean issued = bookDao.issueBook(issueBook);

        if (!issued) {
            throw new RuntimeException(
                    "Book does not exist or no copies are available."
            );
        }

        // Fetch complete book details for the response.
        Book book = bookDao.getBookById(reqDto.getBook_Id());

        issueBook.setB_id(book);

        // Convert entity into response DTO.
        return mapper.mapBookIssueToResponse(issueBook);
    }

    public List<myBooksResponseDTO> getMyBooks(Integer studentId) {
        return bookDao.getMyBooks(studentId);
    }
}
