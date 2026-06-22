package uz.imaan;

public class UniversityStudent {
    private String name;
    private double gpa;
    private int attendance;
    private int course;


    public UniversityStudent ( String name, double gpa, int attendance, int course){
        this.name=name;
        if (gpa >= 0 && gpa <= 4) {
            this.gpa = gpa;
        } else {
            System.out.println("gpa 0 bn 4 orasida");
        }
        if (attendance >= 0 && attendance <= 100) {
            this.attendance = attendance;
        } else {
            System.out.println("attendance 0 bn 100 orasida");
        }
        this.course = course;
    }
    public void upgradeCourse() {
        course++;
    }
    public void showInfo() {
        System.out.println("name : " + name);
        System.out.println("gpa : " + gpa);
        System.out.println("attendance: " + attendance);
        System.out.println("course: " + course);
        if (gpa > 3.5) {
            System.out.println("Scholarship student");
        }
    }



}
