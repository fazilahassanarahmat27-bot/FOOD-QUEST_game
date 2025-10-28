import greenfoot.*;

public class Tomato extends Food
{
    // Variabel untuk animasi
    private GreenfootImage[] frames;
    private int animationCounter = 0;
    private int currentFrame = 0;
    
    public Tomato()
    {
        loadImages();
    }
    
    private void loadImages()
    {
        // Load 2 frame animasi
        frames = new GreenfootImage[2];
        frames[0] = new GreenfootImage("tomato.png");
        frames[1] = new GreenfootImage("tomatoidle1.png");
        
        // Set image awal
        setImage(frames[0]);
    }
    
    public void act()
    {
        updateAnimation();
    }
    
    private void updateAnimation()
    {
        animationCounter++;
        
        // Ganti frame setiap 15 act (animasi lambat untuk idle)
        if(animationCounter % 15 == 0)
        {
            currentFrame = (currentFrame + 1) % 2;
            setImage(new GreenfootImage(frames[currentFrame]));
        }
        
    }
}