package com.in.Library_Management.Controller.Admin;

import com.in.Library_Management.DTO.Admin.addBookByAdminRequestDTO;
import com.in.Library_Management.DTO.Admin.addBookByAdminResponseDTO;
import com.in.Library_Management.DTO.Admin.getAllStudentsInfoResponseDTO;
import com.in.Library_Management.DTO.getAllBooksResponseDTO;
import com.in.Library_Management.Service.Admin.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/admin")
public class Admin_Controller {

    private final AdminService adminService;
    public Admin_Controller(AdminService adminService){
        this.adminService=adminService;
    }

    @PostMapping
    public ResponseEntity<addBookByAdminResponseDTO> addBookByAdmin(@RequestBody addBookByAdminRequestDTO adminReqDto){
        addBookByAdminResponseDTO addByAdmin= adminService.addBookToLibrary(adminReqDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(addByAdmin);
    }

    @GetMapping
    public ResponseEntity<List<getAllBooksResponseDTO>> getAllBooks(){
        List<getAllBooksResponseDTO> allBooks = adminService.showBooks();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(allBooks);
    }

    @DeleteMapping("/books/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable Integer bookId) {
        adminService.deleteBook(bookId);
        return ResponseEntity.ok("Book deleted successfully");
    }

    @GetMapping("/students")
    public ResponseEntity<List<getAllStudentsInfoResponseDTO>> getAllStudents() {

        List<getAllStudentsInfoResponseDTO> students =
                adminService.getAllStudents();

        return ResponseEntity.ok(students);
    }

    @PutMapping("/books/{bookId}")
    public ResponseEntity<addBookByAdminResponseDTO> updateBook(
            @PathVariable Integer bookId,
            @RequestBody addBookByAdminRequestDTO reqDto) {

        addBookByAdminResponseDTO response =
                adminService.updateBook(bookId, reqDto);

        return ResponseEntity.ok(response);
    }

}
