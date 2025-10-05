package com.mile1.service;
import com.mile1.bean.student;

public class StudentService{
	public int findNumberOfNullMarks(student data[]) {
		int count = 0;
        for (student student : data) {
            if (student != null && student.getMarks() == null) {
                count++;
            }
        }
        return count;
    }
    
    public int findNumberOfNullNames(student data[]) {
        int count = 0;
        for (student student : data) {
            if (student != null && student.getName() == null) {
                count++;
            }
        }
        return count;
	}
    public int findNumberOfNullObjects(student data[]) {
        int count = 0;
        for (student student : data) {
            if (student == null) {
                count++;
            }
        }
        return count;
    }
}
