class Festival{
String name;
String month;
int people;
String place;
public Festival(){
name = "Festival";
month = "Month";
people= 0;
place="Place";
}
void display(){
    System.out.println("Name_of_Festival: "+name);
    System.out.println("Month_of_Festival: "+month);
    System.out.println("Number_of_People: "+people);
    System.out.println("Place_of_celebration: "+place);
}
}

class Diwali extends Festival{
public Diwali(String n,String m,int p,String pl){
super.name = n;
super.month = m;
super.people= p;
super.place=pl;
}
}

class IndependenceDay extends Festival{
public IndependenceDay(String n,String m,int p,String pl){
super.name = n;
super.month = m;
super.people= p;
super.place=pl;
}
}

public class Main {
    public static void main(String[] args) {
        Festival f1= new Festival();
        f1.display();
        Diwali d1= new Diwali("Diwali","October",50000,"Delhi");
        d1.display();
        IndependenceDay i1= new IndependenceDay("Independence Day", "August", 100000, "India");
        i1.display();
    }
}


