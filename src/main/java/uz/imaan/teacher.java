package uz.imaan;

public class teacher {
    private String name;
    private String lastName;
    private int age;
    private String fan;
    private int students;
    private String universtitet;

    public teacher (){}
    public teacher (String name ,String lastName, int age, String fan, int students, String universtitet ){
        this.name= name;
        this.lastName= lastName;
        this.age=age;
        this.fan=fan;
        this.students=students;
        this.universtitet=universtitet;
    }

    public String getName() {return name;}

    public String getLastName() {return lastName;}

    public int getAge() {return age;}

    public String getFan() {return fan;}

    public int getStudents() {return students;}

    public String getUniverstitet() {return universtitet;}
}
