import greenfoot.*;

public class CreditScreen extends Actor {
    private GreenfootImage background;

    public CreditScreen() {
        // Buat image sementara, akan diganti di addedToWorld
        background = new GreenfootImage(1, 1);
        setImage(background);
    }

    public void addedToWorld(World world) {
        int width = world.getWidth();
        int height = world.getHeight();

        // Buat background hitam transparan fullscreen
        background = new GreenfootImage(width, height);
        background.setColor(new Color(0, 0, 0, 180)); // hitam transparan
        background.fillRect(0, 0, width, height);

        // Muat gambar overlay
        GreenfootImage overlay = new GreenfootImage("CreditOverlay.png");

        // Tempatkan overlay di tengah
        int x = (width - overlay.getWidth()) / 2;
        int y = (height - overlay.getHeight()) / 2;
        background.drawImage(overlay, x, y);

        // Set sebagai image actor
        setImage(background);
    }
}