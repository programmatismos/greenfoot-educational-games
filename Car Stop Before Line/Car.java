import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Car here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Car extends Actor
{
    // These are the "Declarations" - you need these!
    private double speed = 0;
    private double acceleration = 0.2;
    private double friction = 0.98;
    private boolean moving = true;
    
    /**
     * Act - do whatever the Car wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (moving) {
            checkInput();
            applyPhysics();
        }
    }
    
    private void checkInput() {
        if (Greenfoot.isKeyDown("space")) {
            speed += acceleration; // Hold space to gas it!
        } else {
            speed *= friction; // Let go to coast/slow down
        }
    
        // Stop the car completely if it's going very slow
        if (speed < 0.1 && !Greenfoot.isKeyDown("space")) {
            speed = 0;
            if (speed == 0 && getX() > 100) { // If stopped after starting
                moving = false;
                calculateScore();
            }
        }
    }
    
    private void applyPhysics() {
        move((int)speed);
    }
    
    private void calculateScore() {
        int finishLineX = 700;
        int carX = getX();
        
        if (carX > finishLineX) {
            getWorld().showText("Crashed! Score: 0", 400, 300);
        } else {
            int distance = finishLineX - carX;
            int score = Math.max(0, 1000 - distance); // Closer = higher score
            getWorld().showText("Stopped! Score: " + score, 400, 300);
        }
    }

}
