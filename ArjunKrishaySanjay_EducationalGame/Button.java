import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Button here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Button extends Actor
{
    private World link;
    private String imageName;
    private GreenfootImage normalImage;
    private GreenfootImage hoverImage;
    /**
     * Act - do whatever the Button wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
   
    public Button(String imageName, World link){
        this.link = link;
        this.imageName = imageName;
       
        normalImage = new GreenfootImage(imageName);
        hoverImage = new GreenfootImage(imageName);
       
        hoverImage.scale((int)(normalImage.getWidth()*1.1),(int)(normalImage.getHeight()*1.1));
       
        setImage(normalImage);
       
    }
   
    private void hover()
    {
        if (Greenfoot.mouseMoved(this))
        {
            setImage(hoverImage);
        }
    }
   
    private void click()
    {
        if (Greenfoot.mouseClicked(this))
        {
            Greenfoot.setWorld(link);
        }
        else if (Greenfoot.mouseMoved(null))
        {
            setImage(normalImage);
        }
    }
   
    public void act()
    {
        click();
        hover();
    }
}