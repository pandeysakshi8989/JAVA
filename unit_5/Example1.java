//Code to illustrate paint  
//method gets called again 
//and again 
import java.applet.*;

//to access showStatus() 
import java.awt.*;//Graphic 

//class is available in this package 
import java.util.Date;

//to access Date object 
public class Example1 extends Applet 
{ 
public void paint(Graphics g) 
{ 
    
Date dt = new Date(); 
super.showStatus("Today is" + dt);

//in this line, super keyword is 
// avoidable too. 
} 
}