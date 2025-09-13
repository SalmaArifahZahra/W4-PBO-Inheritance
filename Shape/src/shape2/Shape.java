/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape2;

/**
 *
 * @author Dell
 */
public class Shape {
    private String color;
    private boolean filled;
    
    public Shape(){
        this.color = "green";
        this.filled = true;
    }
    
    public Shape(String color, boolean filled) { // 1st (default) constructor
        this.color = color;
        this.filled = filled;
    }
    
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color = color;
    }
    
    public boolean isFilled(){
        return filled;
    }
    
    public void setFilled(boolean filled){
        this.filled = filled;
    }
    
    public  void setFilled(String color){
        this.color = color;
    }
    
    @Override
    public String toString() {
        return "A Shape with color of " + color + " and " + (filled ? "filled" : "Not filled");
    }

}
