public class O7 {
    
}
class Student implements Cloneable{
    
    int id = 1;
    String name = "Vishnu";

    @Override
    public Object clone() throws CloneNotSupportedException{
        
        return super.clone();  // shallow copy
    }

    public static void main(String[] args) throws Exception{
        
        Student s1 = new Student();
        Student s2 = (Student) s1.clone();

        System.out.println(s1.name); // Vishnu
        System.out.println(s2.name); // Vishnu
    }
}