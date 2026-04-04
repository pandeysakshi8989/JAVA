public class In2 {
    
}
class Student{
    
    //data member (also instance variable) 
    int id; 
    
    //data member (also instance variable)  
    String name;

    public static void main(String args[]){
        
        //creating an object of Student
        Student s1=new Student();  
        System.out.println(s1.id);  
        System.out.println(s1.name);  
    }  
}

import java.io.*;

// Interface Declared
interface testInterface{
  
    // public, static and final
    final int a = 10;

    // public and abstract
    void display();
}

// Class implementing interface
class TestClass implements testInterface{
  
    // Implementing the capabilities of Interface
    public void display(){ 
      System.out.println("Geek"); 
    }
}

class Geeks{
    
    public static void main(String[] args){
        
        TestClass t = new TestClass();
        t.display();
        System.out.println(t.a);
    }
}