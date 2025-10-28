import greenfoot.*;

public class SpikyBall extends Enemy
{
    private int rotationSpeed = 5;
    
    public SpikyBall()
    {
        setImage("spikyball.png");
    }
    
    public void act()
    {
        moveAndRotate();
    }
    
    private void moveAndRotate()
    {
        // Bergerak horizontal
        setLocation(getX() + (speed * direction), getY());
        
        // Rotasi terus menerus
        turn(rotationSpeed);
        
        // Balik arah di tepi
        if(getX() <= 20 || getX() >= getWorld().getWidth() - 20)
        {
            direction *= -1;
        }
        
        // Atau balik arah jika nabrak platform
        if(isTouching(Platform.class))
        {
            direction *= -1;
        }
    }
}