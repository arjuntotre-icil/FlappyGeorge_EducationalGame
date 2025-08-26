import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Score here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Score extends Actor
{
    // Initialize the score to 0 only when the program first runs
    public static int score = 0;

    public Score() {
    }


    public void act() {
        World myWorld = getWorld();
        // Make sure to check if myWorld is not null before using it
        if (myWorld != null) {
            myWorld.showText(String.valueOf(score), 300, 100);
        }
    }

    public static void add(int num) {
        score += num;
    }
    
    public static void reset() {
        score = 0;
    }
}
