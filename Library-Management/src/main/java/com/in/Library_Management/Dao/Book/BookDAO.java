package com.in.Library_Management.Dao.Book;

import com.in.Library_Management.DTO.myBooksResponseDTO;
import com.in.Library_Management.Entity.Book;
import com.in.Library_Management.Entity.BookIssue;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;


import java.sql.Timestamp;
import java.util.List;

@Repository
public class BookDAO {

    private final JdbcTemplate jdbc ;
    public BookDAO(JdbcTemplate jdbc){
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

    public List<Book> getBooks(){
        String sql = """
                select b_id, b_name,b_author,b_isbn,b_price
                 b_copies, b_available_copies
                from book
                """;
        return jdbc.query(sql,rowMapper);
    }
    public boolean issueBook(BookIssue issueBook) {

        // First decrease available copies.
        // It will only update if at least one copy is available.

        String updateSql = """
                UPDATE book
                SET b_available_copies = b_available_copies - 1
                WHERE b_id = ?
                AND b_available_copies > 0
                """;

        int updatedRows = jdbc.update(
                updateSql,
                issueBook.getB_id().getB_Id()
        );

        if (updatedRows == 0) {
            return false;
        }

        // Insert the issue record.

        String insertSql = """
                INSERT INTO book_issue
                (b_id, s_id, issued_at, status)
                VALUES (?, ?, ?, ?)
                """;

        jdbc.update(
                insertSql,
                issueBook.getB_id().getB_Id(),
                issueBook.getS_id().getS_Id(),
                Timestamp.valueOf(issueBook.getIssuedAt()),
                issueBook.getStatus()
        );

        return true;
    }

    public Book getBookById(Integer bookId) {

        String sql = """
                SELECT b_id, b_name, b_author, b_isbn,
                       b_price, b_copies, b_available_copies
                FROM book
                WHERE b_id = ?
                """;

        return jdbc.queryForObject(sql, rowMapper, bookId);
    }

    public List<myBooksResponseDTO> getMyBooks(Integer studentId) {

        String sql = """
            SELECT
                b.b_id,
                b.b_name,
                b.b_author,
                b.b_isbn,
                b.b_copies,
                b.b_available_copies,
                bi.issued_at,
                bi.return_at,
                bi.status
            FROM book_issue bi
            INNER JOIN book b
                ON bi.b_id = b.b_id
            WHERE bi.s_id = ?
            AND bi.status = 'ISSUED'
            """;

        return jdbc.query(sql, (rs, rowNum) -> {

            myBooksResponseDTO dto = new myBooksResponseDTO();

            dto.setB_Id(rs.getInt("b_id"));
            dto.setB_Name(rs.getString("b_name"));
            dto.setB_Author(rs.getString("b_author"));
            dto.setB_Isbn(rs.getString("b_isbn"));
            dto.setB_Copies(rs.getInt("b_copies"));
            dto.setB_AvailableCopies(
                    rs.getInt("b_available_copies")
            );

            dto.setIssuedAt(
                    rs.getTimestamp("issued_at").toLocalDateTime()
            );

            java.sql.Timestamp returnTimestamp =
                    rs.getTimestamp("return_at");

            if (returnTimestamp != null) {
                dto.setReturnAt(returnTimestamp.toLocalDateTime());
            }

            dto.setStatus(rs.getString("status"));

            return dto;
        }, studentId);
    }

}
