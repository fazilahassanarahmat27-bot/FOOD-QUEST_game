import greenfoot.*;

public class ObjectiveDisplay extends Actor
{
    private int collected = 0;
    private int total = 0;
    
    public ObjectiveDisplay()
    {
        updateObjective(0, 0);
    }
    
    public void updateObjective(int collected, int total)
    {
        this.collected = collected;
        this.total = total;
        
        // Buat panel background
        GreenfootImage img = new GreenfootImage(250, 35);
        
        // Background gelap dengan transparansi
        img.setColor(new Color(0, 0, 0, 180));
        
        // Border - hijau jika selesai, putih jika belum
        if(collected >= total && total > 0)
        {
            img.setColor(new Color(0, 255, 0)); // Hijau
        }
        else
        {
            img.setColor(new Color(200, 200, 200)); // Abu-abu terang
        }
        
        // Icon makanan 🍔
        img.setColor(Color.ORANGE);
        img.setFont(new Font("Arial", false, false, 24));
        img.drawString("[🍔]", 10, 25);
        
        // Text "Collect Food:"
        img.setColor(Color.WHITE);
        img.setFont(new Font("Arial", true, false, 16));
        img.drawString("Collect Food:", 40, 15);
        
        // Progress number - hijau jika selesai
        if(collected >= total && total > 0)
        {
            img.setColor(Color.GREEN);
        }
        else
        {
            img.setColor(Color.YELLOW);
        }
        img.setFont(new Font("Arial", true, false, 22));
        img.drawString(collected + "/" + total, 160, 25);
        
        setImage(img);
    }
    
    public boolean isComplete()
    {
        return collected >= total && total > 0;
    }
}