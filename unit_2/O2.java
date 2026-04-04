public class O2 {
    
}
class Student{
    
    String name = "Vishnu";
    int age = 21;

    @Override
    public String toString(){
        
        return "Student{name='" + name + "', age=" + age + "}";
    }

    public static void main(String[] args) {
        Student s = new Student();
        
         // Calls overridden toString()
        System.out.println(s.toString()); 
    }
}