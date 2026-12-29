/* write a program to create student class consist of roll no. , name, marks1, marks2, marks3, write a method to calculate sum and percentage and display them .
Pass the subject marks as the input use constructor to initialize student details. Create 3 objects and display the details of 3 students */ 

class Student {
    int rollno ;
    String name;
    float marks1;
    float marks2;
    float marks3;

    Student(int r, String nm, float m1, float m2, float m3){
        rollno = r;
        name = nm;
        marks1 = m1;
        marks2 = m2;
        marks3 = m3;
    }

    void display() {
        float s = marks1 + marks2 + marks3 ;
        System.out.println("Sum = "+s);
        float per = s/3 ;
        System.out.println("Percentage = "+per);
    }
}

class SDetails {
    public static void main(String args[]) {
        Student s1 = new Student(1,"Ram",80,85,83);
        Student s2 = new Student(2,"Sam",75,78,88);
        Student s3 = new Student(3,"Riya",80,81,82);
        s1.display();
        s2.display();
        s3.display();
    }
}
