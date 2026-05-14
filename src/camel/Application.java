package camel;

import java.util.ArrayList;

/**
 * Main Application - Improved desert scene with more cacti
 * Author: Grok
 */
public class Application {
    
    private ArrayList<Camel> camels;   // aggregate
    private DesertSand sand;
    private Sun sun;
    private ArrayList<Cactus> cacti;   // aggregate - multiple cacti
    private ArrayList<Cloud> clouds;   // aggregate

    public Application() {
        camels = new ArrayList<>();
        cacti = new ArrayList<>();
        clouds = new ArrayList<>();

        // Camels at different positions
        camels.add(new Camel(350, 420, 280, 160));
        camels.add(new Camel(820, 390, 260, 150));
        camels.add(new Camel(1250, 410, 290, 170));

        // Background
        sand = new DesertSand(0, 550, 2500, 500);
        sun = new Sun(180, 70, 75);

        // More Cacti (Task: improve scene)
        cacti.add(new Cactus(180, 480, 95));
        cacti.add(new Cactus(650, 495, 80));
        cacti.add(new Cactus(1050, 475, 110));
        cacti.add(new Cactus(1650, 505, 85));
        cacti.add(new Cactus(450, 510, 70));

        // Clouds
        clouds.add(new Cloud(300, 120, 120, 50));
        clouds.add(new Cloud(700, 80, 150, 55));
        clouds.add(new Cloud(1100, 140, 100, 45));
        clouds.add(new Cloud(1550, 90, 130, 50));

        // Demo moveTo
        camels.get(1).moveTo(850, 380);
    }

    public void draw() {
        // Sky
        Canvas.PEN.setColor(new java.awt.Color(135, 206, 235));
        Canvas.PEN.fillRect(0, 0, 2000, 900);

        sun.draw();
        
        for (Cloud cloud : clouds) cloud.draw();
        
        sand.draw();

        for (Cactus cactus : cacti) cactus.draw();

        // Draw camels with intersection detection
        for (Camel c : camels) {
            boolean overlap = false;
            for (Camel other : camels) {
                if (c != other && c.intersects(other, 30)) {
                    overlap = true;
                    break;
                }
            }
            c.draw(overlap);
        }
    }
}