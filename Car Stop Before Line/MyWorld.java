import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld() {    
        super(800, 600, 1); 
        // Draw a vertical line at x = 700
        getBackground().setColor(Color.RED);
        getBackground().fillRect(700, 0, 5, 600); 
        
        addObject(new Car(), 50, 300);
    }
}
