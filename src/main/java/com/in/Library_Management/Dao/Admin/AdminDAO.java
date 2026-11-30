package com.in.Library_Management.Dao.Admin;

import com.in.Library_Management.Entity.Book;
import com.in.Library_Management.Entity.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdminDAO {

    private final JdbcTemplate jdbc;
    public AdminDAO(JdbcTemplate jdbc){
        this.jdbc=jdbc;
    }
    RowMapper<Book> rowMapper=(resultSet, rowNum)->{
        Book book = new Book();
        book.setB_Id(resultSet.getInt("b_id"));
        book.setB_Name(resultSet.getString("b_name"));
        book.setB_Author(resultSet.getString("b_author"));
        book.setB_Isbn(resultSet.getString("b_isbn"));
        book.setB_Copies(resultSet.getInt("b_copies"));
        book.setB_AvailableCopies(resultSet.getInt("b_available_copies"));
        return book;
    };
    public Book saveBook(Book book){
        String sql = """
                INSERT INTO book
                (b_name, b_author, b_isbn, b_price, b_copies, b_available_copies)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        jdbc.update(
                sql,
                book.getB_Name(),
                book.getB_Author(),
                book.getB_Isbn(),
                book.getB_Price(),
                book.getB_Copies(),
                book.getB_AvailableCopies()
        );
        return book;
    }
    public List<Book> getBooks(){
        String sql = """
                select b_id, b_name,b_author,b_isbn, b_copies, b_available_copies
                from book
                """;
        return jdbc.query(sql,rowMapper);
    }

    public void deleteBook(Integer bookId) {
        String sql = "DELETE FROM book WHERE b_id = ?";
        jdbc.update(sql, bookId);
    }
    public List<Student> getAllStudents() {

        String sql = "SELECT * FROM student";

        return jdbc.query(sql, (rs, rowNum) -> {

            Student student = new Student();

            student.setS_Id(rs.getInt("s_id"));
            student.setS_Name(rs.getString("s_name"));
            student.setS_Email(rs.getString("s_email"));
            student.setS_Age(rs.getInt("s_age"));
            student.setS_MobileNo(rs.getString("s_mobile_no"));

            return student;
        });
    }


    public int updateBook(Integer bookId, Book book) {

        String sql = """
            UPDATE book
            SET b_name = ?,
                b_author = ?,
                b_isbn = ?,
                b_price = ?,
                b_copies = ?,
                b_available_copies = ?
            WHERE b_id = ?
            """;

        return jdbc.update(
                sql,
                book.getB_Name(),
                book.getB_Author(),
                book.getB_Isbn(),
                book.getB_Price(),
                book.getB_Copies(),
                book.getB_AvailableCopies(),
                bookId
        );
    }

}
