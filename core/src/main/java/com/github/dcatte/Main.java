package com.github.dcatte;

import com.badlogic.gdx.Game;
import com.github.dcatte.screens.MainMenuScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
    @Override
    public void create() {
        setScreen(new MainMenuScreen());
    }
}
