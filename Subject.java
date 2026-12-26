public class Subject {
     String name;
     double marks;
    double credits;

    Subject(String name,double marks,double credits) {
        this.name = name;
        this.marks = marks;
        this.credits = credits;
    }
    public double getGradepoint(){
        if(marks>=90){
            return 10.0;
        }
        else if (marks >= 80) {
            return 9.0;
        }
        else if(marks>=70){
            return 8.0;
        }
        else if(marks>=60){
            return 7.0;
        }
        else if(marks>=50){
            return 6.0;
        }
        else if(marks>=40){
            return 5.0;
        }
        else{
            return 0.0;
        }

    }

    public String getLetterPoint(){
        if(marks>=90){
            return "A++";
        }
        else if(marks>=80){

            return "A+";
        }
        else if(marks>=70){
            return "A";
        }
        else if(marks>=60){
            return "B+";
        }
        else if(marks>=50){
            return "B";
        }else if(marks>=40){
            return "C";
        }
        else{
            return "F";
        }





    }


}

