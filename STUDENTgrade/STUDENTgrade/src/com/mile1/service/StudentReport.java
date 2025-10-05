package com.mile1.service;
import com.mile1.bean.student;
import com.mile1.exception.NullMarksArrayException;
import com.mile1.exception.NullNameException;
import com.mile1.exception.NullStudentException;
public class StudentReport{
public String findGrade(student studentObject) {
	int []marks=studentObject.getMarks();
	for(int mark:marks)
	{
		if(mark<35)
			return "F";
	}
	int sum=0;
	for(int mark:marks)
	{
		sum+=mark;
	}
	if(sum<=150)
	{
		return "D";
	}
	else if(sum>150 && sum<=200)
	{
		return "C";
	}
	else if(sum>200 && sum<=250)
	{
		return "B";
	}
	else if(sum>250 && sum<=300)
	{
		return "A";
	}
	else
		return "D";
}
public String validate(student studentObject)throws NullStudentException,NullNameException,NullMarksArrayException{
	if(studentObject==null)
	{
		throw new NullStudentException();
	}
	if(studentObject.getName()==null)
	{
		throw new NullNameException();
	}
	if(studentObject.getMarks()==null)
	{
		throw new NullMarksArrayException();
	}
  return findGrade(studentObject);
}
}