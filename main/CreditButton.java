import greenfoot.*;

public class CreditButton extends Actor implements Clickable
{
    public CreditButton()
    {
        setImage("Credit.png");
        GreenfootImage image = getImage();
        image.scale(image.getWidth() / 2, image.getHeight() / 2); // setengah ukuran
        setImage(image);
    }

    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            onClick(); // panggil dari interface
        }
    }

    @Override
    public void onClick()
    {
        MyWorld world = (MyWorld) getWorld();
        world.showCredits(); // aksi saat diklik
    }
}