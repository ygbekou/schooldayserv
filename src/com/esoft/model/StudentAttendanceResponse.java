package com.esoft.model;

import java.util.List;

import com.esoft.vo.AnyVO;

public class StudentAttendanceResponse {
    private AnyVO student;
    private List<AnyVO> courses;

    public AnyVO getStudent() { return student; }
    public void setStudent(AnyVO student) { this.student = student; }
    public List<AnyVO> getCourses() { return courses; }
    public void setCourses(List<AnyVO> courses) { this.courses = courses; }
}
