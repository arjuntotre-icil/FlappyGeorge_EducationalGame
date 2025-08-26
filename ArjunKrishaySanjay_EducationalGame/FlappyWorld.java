import greenfoot.*;  

public class FlappyWorld extends World
{
    private boolean isGameOver = false;

    public FlappyWorld() {    
        super(600, 400, 1, false);
        prepare(true); // 'true' means reset the score
    }

    // Constructor for keeping the score(if the user gets the question right)
    public FlappyWorld(boolean keepScore) {
        super(600, 400, 1, false);
        prepare(false); // 'false' means don't reset the score
    }

    private void prepare(boolean shouldResetScore) {
        if (shouldResetScore) {
            Score.reset();
        }

        addObject(new Bird(), 100, 300);
        addObject(new Pipe(), 300, 175);
        addObject(new Pipe(), 600, 175);
        addObject(new Score(), 300, 100); 
    }

    public void act() {
        if (isGameOver) {
            showText("Press 'R' to restart", 300, 50);
            if (Greenfoot.isKeyDown("r")) {
                Greenfoot.setWorld(new FlappyWorld());
            }
        }
    }

    public void gameOver() {
        isGameOver = true;
        addObject(new GameOver(), 300, 200);
    }
}