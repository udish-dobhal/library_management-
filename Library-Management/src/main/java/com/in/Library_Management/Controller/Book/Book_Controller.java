package com.in.Library_Management.Controller.Book;

import com.in.Library_Management.DTO.getAllBooksResponseDTO;
import com.in.Library_Management.DTO.myBooksResponseDTO;
import com.in.Library_Management.DTO.selectBookByIdRequestDTO;
import com.in.Library_Management.DTO.selectBookByIdResponseDTO;
import com.in.Library_Management.Service.Book.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/books")
public class Book_Controller {

    private final BookService bookService;

    public Book_Controller(BookService bookService){
        this.bookService=bookService;
    }

    @GetMapping
    public ResponseEntity<List<getAllBooksResponseDTO>> getAllBooks(){
        List<getAllBooksResponseDTO> allBooks = bookService.addBooks();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(allBooks);
    }

    @PostMapping
    public ResponseEntity<selectBookByIdResponseDTO> selectBookById(@RequestBody selectBookByIdRequestDTO reqDTO){
        selectBookByIdResponseDTO bookRespDto = bookService.selectBook(reqDTO);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(bookRespDto);

    }


    @GetMapping("/my-books/{studentId}")
    public ResponseEntity<List<myBooksResponseDTO>> getMyBooks(
            @PathVariable Integer studentId) {

        List<myBooksResponseDTO> books =
                bookService.getMyBooks(studentId);

        return ResponseEntity.ok(books);
    }

}
