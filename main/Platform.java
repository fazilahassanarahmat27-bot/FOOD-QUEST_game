import greenfoot.*;

public class Platform extends Actor
{
    public Platform()
    {
        // Constructor default (18x18)
        this(18, 18);
    }
    
    public Platform(int width, int height)
    {
        // Constructor dengan ukuran custom
        // Ganti dengan asset platform Anda
        // setImage("platform.png");
        GreenfootImage img = new GreenfootImage(width, height);
        img.setColor(Color.GREEN);
        img.fillRect(0, 0, width, height);
        setImage(img);
    }
    
    public void act()
    {
        // Platform tidak bergerak (static)
        // Jika ingin platform bergerak, tambahkan kode di sini
    }
}   