package com.k22cnt.pvda.day01.service;

import com.k22cnt.tvc.day01.entity.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class StudentService {
    // Tạo danh sách sinh viên
    List<Student> students = new ArrayList<Student>();
    public  StudentService(){
        // Thêm 5 sinh viên
        students.add(new Student(1L, "Nguyen Van A", 20, "Male", "Hà Nội", "0901234567", "vana@example.com"));
        students.add(new Student(2L, "Tran Thi B", 21, "Female", "TP. Hồ Chí Minh", "0912345678", "thib@example.com"));
        students.add(new Student(3L, "Le Van C", 22, "Male", "Đà Nẵng", "0923456789", "vanc@example.com"));
        students.add(new Student(4L, "Pham Thi D", 19, "Female", "Cần Thơ", "0934567890", "thid@example.com"));
        students.add(new Student(5L, "Hoang Van E", 23, "Male", "Hải Phòng", "0945678901", "vane@example.com"));
    }

    // Lấy toàn bộ danh sách sinh viên
    public List<Student> getStudents() {
        return  students;
    }

}
