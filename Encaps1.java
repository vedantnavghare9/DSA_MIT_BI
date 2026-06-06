class Student{
    private int rollNo ;
    private String name ;
    private int age ;
    private String course ;

    int getrollno(){
        return this.rollNo;

    }
    void setrollno(int rollNo){
        this.rollNo = rollNo;
    }
    String getname(){
        return this.name;
    }
    void setname(String n){
        this.name = n;
    }
    int getage(){
        return this.age;
    }
    void setage(int a){
        this.age = a;
    }
    String getcourse(){
        return this.course;
    }
    void setcourse(String c){
        this.course= c;
    }


    void eat(){
        System.out.println("Eating...");
    }
    void study(){
        System.out.println("Study...");
    }

}

public class Encaps1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.setname("vedant");
        System.out.println(s.getname());
        s.setage(20);
        System.out.println(s.getage());
        s.setcourse("AIA");
        System.out.println(s.getcourse());

        
    }
    
}
