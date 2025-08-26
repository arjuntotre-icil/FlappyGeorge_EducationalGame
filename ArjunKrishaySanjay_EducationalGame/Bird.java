import greenfoot.*;  
import java.util.List;
import java.util.ArrayList;

public class Bird extends Actor {
    private static final double FLAP = 2.5;
    private static final double GRAVITY = 0.09;
    private static boolean dead;
    private static boolean answeringQuestion;

    private double yVel = 0;
    private double y = 300;
    private boolean oldSpace = false;
    private boolean oldTouchingPipe = false;

    public Bird() {
        getImage().scale(106, 106);
        dead = false;
        answeringQuestion = false;
    }

    public void act() {
        if (answeringQuestion) {
            return;
        }

        yVel += GRAVITY;

        if (spacePressed()) {
            yVel = -FLAP;
        }

        y += yVel;
        setLocation(getX(), y);
        setRotation((int)(yVel * 16));

        if (isAtEdge()) {
            die();
        }

        boolean touchingPipe = false;
        for (Pipe pipe : getWorld().getObjects(Pipe.class)) {
            if (Math.abs(pipe.getX() - getX()) < 40 && Math.abs(pipe.getY() + 30 - getY()) > 37) {
                die();
            }
            if (Math.abs(pipe.getX() - getX()) < 40) {
                touchingPipe = true;
            }
        }

        if (!oldTouchingPipe && touchingPipe && !dead) {
            Score.add(1);
        }
        oldTouchingPipe = touchingPipe;

        if (dead) {
            ((FlappyWorld)getWorld()).gameOver();
            getWorld().removeObject(this);
        }
    }

    private void die() {
        if (!answeringQuestion) {
            answeringQuestion = true;
            getWorld().addObject(new Question(), 
            getWorld().getWidth() / 2, getWorld().getHeight() / 2);
        }
    }

    private boolean spacePressed() {
        boolean pressed = !oldSpace && Greenfoot.isKeyDown("space");
        oldSpace = Greenfoot.isKeyDown("space");
        return pressed;
    }

    public static boolean isAlive() {
        return !dead;
    }

    public static void setAlive() {
        answeringQuestion = false;
    }

    public static void setDead() {
        dead = true;
        answeringQuestion = false;
    }

    public void setLocation(double x, double y) {
        super.setLocation((int)x, (int)y);
    }
}

class Question extends Actor {
    private String question;
    private String[] answers;
    private int correctAnswer;

    public Question() {
        Object[][] qa = {
            {"Who was the first president of the United States?", new String[]{"George Washington", "Thomas Jefferson", "John Adams"}, 0},
            {"During the Revolutionary War, Alexander Hamilton served as a trusted aide to which general?", new String[]{"George Washington", "Marquis De Lafayette", "Abraham Lincoln"}, 0},
            {"What country did the American colonies rebel against?", new String[]{"Great Britain", "France", "Spain"}, 0},
            {"What major battle is considered the turning point of the American Revolution?", new String[]{"Battle of Trenton", "Battle of Yorktown", "Battle of Saratoga"}, 2},
            {"George Washington famously crossed which river during the Revolutionary War?", new String[]{"The Hudson River", "The Delaware River", "The Potomac River"}, 1},
            {"Who said the famous quote, 'Give me liberty, or give me death!' ", new String[]{"John Adams", "Alexander Hamilton", "Patrick Henry"}, 2},
            {"What were the Colonists who remained loyal to the British during the war called?", new String[]{"Patriots", "Loyalists", "Idiots"}, 1},
        };
        
        int questionIndex = Greenfoot.getRandomNumber(qa.length);
        question = (String)qa[questionIndex][0];
        answers = (String[])qa[questionIndex][1];
        correctAnswer = (int)qa[questionIndex][2];
    }
    
    protected void addedToWorld(World world) {
        GreenfootImage image = new GreenfootImage("american_flag.png");
        //set background for questions as American Flag
        image.scale(world.getWidth(), world.getHeight());
        //set to height of the world
        image.setColor(new Color(0, 0, 0, 150));
        //give some color to the questions for ease of reading
        image.fillRect(20, 20, image.getWidth() - 40, image.getHeight() - 40);
        image.setColor(Color.WHITE);
        //draw the string onto the screen based on the random question picked from the array
        image.drawString(question, 50, 100);
        for (int i = 0; i < answers.length; i++) {
            image.drawString((i + 1) + ": " + answers[i], 50, 150 + i * 50);
        }
        setImage(image);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            MouseInfo mouse = Greenfoot.getMouseInfo();
            int y = mouse.getY();
            int selectedAnswer = -1;

            if (y > 130 && y < 180) {
                selectedAnswer = 0;
            } else if (y > 180 && y < 230) {
                selectedAnswer = 1;
            } else if (y > 230 && y < 280) {
                selectedAnswer = 2;
            }

            if (selectedAnswer != -1) {
                if (selectedAnswer == correctAnswer) {
                    //if correct, keep score
                    Greenfoot.setWorld(new FlappyWorld(true));
                } else {
                    // Set the bird to dead 
                    Bird.setDead();
                    getWorld().removeObject(this);
                }
            }
        }
    }
}