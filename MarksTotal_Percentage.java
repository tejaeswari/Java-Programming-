class Student_details{
    float subject1;
    float subject2;
    float subject3;
    float totalmarks;

    float calculateTotal(){
        return subject1+subject2+subject3;
    }

    float calculatePercentage(){
        return (totalmarks/300)*100;
    }
}

public class MarksTotal_Percentage {
    public static void main(String[] args) {
        Student_details student1 = new Student_details();

        student1.subject1 = 75;
        student1.subject2 = 83;
        student1.subject3 = 90;
        
        student1.totalmarks = student1.calculateTotal();
        System.out.println("total marks of a student1= "+student1.totalmarks);

        float percentage;
        percentage = student1.calculatePercentage();
        System.out.println("percentage of a student1 = "+ percentage+"%");
    }
}
