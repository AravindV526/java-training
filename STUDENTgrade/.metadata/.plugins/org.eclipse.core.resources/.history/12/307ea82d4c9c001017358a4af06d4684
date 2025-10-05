package com.mile1.main;
import com.mile1.bean.student;
import com.mile1.exception.NullMarksArrayException;
import com.mile1.exception.NullNameException;
import com.mile1.exception.NullStudentException;
import com.mile1.service.StudentReport;
import com.mile1.service.StudentService;

public class StudentMain{
static student data[] = new student[4];
    static {
        for (int i = 0; i < data.length; i++) {
            data[i] = new student(null, null);
        }
        
        data[0] = new student("Sekar", new int[] {35, 35, 35});
        data[1] = new student(null, new int[] {11, 22, 33});
        data[2] = null;
        data[3] = new student("Manoj", null);
    }
 public static void main(String a[]) {
        StudentService studentService = new StudentService();
        StudentReport studentReport = new StudentReport();
        System.out.println("Grades Calculation:");
        String sg = null;
        
        for (int i = 0; i < data.length; i++) {
            try {
                sg= studentReport.validate(data[i]);
            } catch (NullNameException e) {
                sg = "NullNameException occurred";
            } catch (NullMarksArrayException e) {
                sg = "NullMarksArrayException occurred";
            } catch (NullStudentException e) {
                sg = "NullStudentException occurred";
            }
            
            System.out.println("GRADE=" + sg);
        }
        
        System.out.println("Number of Objects with Marks array as null = " 
                + studentService.findNumberOfNullMarks(data));
        
        System.out.println("Number of Objects with Name as null = " 
                + studentService.findNumberOfNullNames(data));
        
        System.out.println("Number of Objects that are entirely null = " 
                + studentService.findNumberOfNullObjects(data));
    }
}
	
