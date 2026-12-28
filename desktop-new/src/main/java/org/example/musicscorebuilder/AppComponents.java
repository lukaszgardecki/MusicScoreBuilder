package org.example.musicscorebuilder;

import org.example.musicscorebuilder.controller.MainController;
import org.example.musicscorebuilder.ui.MainWindow;

public record AppComponents(MainController controller, MainWindow view) {
}
