package com.in.Library_Management.Dao.Student;

import com.in.Library_Management.Entity.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDAO {

    private  final JdbcTemplate jdbc;
    public StudentDAO(JdbcTemplate jdbc){
        this.jdbc=jdbc;
    }
    public int addRegisterStudent(Student student){
        String checkSql =
                "SELECT COUNT(*) FROM student WHERE s_email = ?";

        Integer count = jdbc.queryForObject(
                checkSql,
                Integer.class,
                student.getS_Email()
        );

        if (count != null && count > 0) {
            return 0;
        }
        String sql= """
                insert into student 
                (s_name , s_age , s_email , s_mobile_no) 
                values(?,?,?,?)
                """;
        return jdbc.update(sql,
                student.getS_Name(),
                student.getS_Age(),
                student.getS_Email(),
                student.getS_MobileNo());
    }


//    public Student loginStudent(String email) {
//
//        String sql = """
//            SELECT s_id, s_name, s_email, s_age, s_mobile_no
//            FROM student
//            WHERE s_email = ?
//            """;
//
//        return jdbc.query(
//                sql,
//                rs -> {
//                    if (rs.next()) {
//                        Student student = new Student();
//
//                        student.setS_Id(rs.getInt("s_id"));
//                        student.setS_Name(rs.getString("s_name"));
//                        student.setS_Email(rs.getString("s_email"));
//                        student.setS_Age(rs.getInt("s_age"));
//                        student.setS_MobileNo(rs.getInt("s_mobile_no"));
//
//                        return student;
//                    }
//
//                    return null;
//                },
//                email
//        );
//    }

}
