package nl.han.slksr.scenes;

import com.github.hanyaeger.api.scenes.StaticScene;
import nl.han.slksr.model.Speler;

/**
 * Het eerste scherm welke na starten wordt getoond.
 */
public class FirstScene extends StaticScene {


    @Override
    public void setupScene() {
        foo();
    }

    @Override
    public void setupEntities() {

    }

    /**
     * Dit is de foo methode die echt geweldige dingen doet...
     */
    public void foo() {
        Speler speler = new Speler("Donald");
        Speler speler1 = new Speler("Goofy");

        System.out.println("Aantal speler: " + speler.getAantalSpelers());
        System.out.println("Aantal speler 1: " + speler1.getAantalSpelers());
        System.out.println("Static: " + Speler.getAantalSpelers());
    }
}
