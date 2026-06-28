import java.util.ArrayList;
import java.util.HashMap;

import javax.management.RuntimeErrorException;

class Student{
    int id;
    String name;
}
class Course{
    String code;
    String title;
}
class Registration{
    private Student student;
    private Course course;
    private int mark;
    Registration(Student S,Course C,int m){
        this.student = S;
        this.course = C;
        this.mark = m;
    }
}