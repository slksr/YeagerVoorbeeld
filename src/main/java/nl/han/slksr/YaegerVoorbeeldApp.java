package nl.han.slksr;

import com.github.hanyaeger.api.Size;
import com.github.hanyaeger.api.YaegerGame;
import nl.han.slksr.scenes.FirstScene;

public class YaegerVoorbeeldApp extends YaegerGame {

    public static void main() {

    }

    @Override
    public void setupGame() {
        setGameTitle("Yaeger Voorbeeld");
        setSize(new Size(800, 600));
    }

    @Override
    public void setupScenes() {
        addScene(0, new FirstScene());
    }
}
