
package com.in.Library_Management.Service.Student;

import com.in.Library_Management.DTO.createStudentRequestDTO;
import com.in.Library_Management.DTO.createStudentResponseDTO;
import com.in.Library_Management.Dao.Student.StudentDAO;
import com.in.Library_Management.Entity.Student;
import com.in.Library_Management.ExceptionHandling.UserAlreadyRegisterException;
import com.in.Library_Management.Mapper.mapper;
import org.springframework.stereotype.Service;

@Service
public class StudentRegisterService {

    private final StudentDAO studentDao;

    public StudentRegisterService(StudentDAO studentDao) {
        this.studentDao = studentDao;
    }

    public createStudentResponseDTO addStudent(
            createStudentRequestDTO reqDto) {

        Student student = mapper.mapStudentReqToEntity(reqDto);

        int rowAffected = studentDao.addRegisterStudent(student);

        if (rowAffected == 0) {
            throw new UserAlreadyRegisterException(
                    "Student " + reqDto.getS_Name() + " already registered"
            );
        }

        return mapper.mapEntityToStudentResp(student);
    }
}
