package org.example.musicscorebuilder.mainwindow.top.menu;

import javafx.scene.Node;
import java.util.function.Supplier;

public enum MenuAction {
    NEW("_Nowy...", "Ctrl+N", MenuIcons::newFile),
    OPEN("_Otwórz...", "Ctrl+O", MenuIcons::open),
    CLOSE("Z_amknij", "Ctrl+W", null),
    SAVE("Zapi_sz", "Ctrl+S", MenuIcons::save),
    SAVE_AS("Zapisz j_ako...", "Ctrl+Shift+S", null),
    SAVE_COPY("Zapisz _kopię...", null, null),
    IMPORT_PDF("Importuj P_DF...", null, MenuIcons::importPdf),
    EXPORT("Ek_sportuj...", "Ctrl+D", MenuIcons::export),
    PROJECT_PROPERTIES("Właściwości projektu...", null, null),
    PRINT("Dr_ukuj...", "Ctrl+P", MenuIcons::print),
    EXIT("Zakończ", "Ctrl+Q", null),

    UNDO("_Cofnij", "Ctrl+Z", null),
    REDO("Po_wtórz", "Ctrl+Shift+Z", null);

    private final String text;
    private final String accelerator;
    private final Supplier<Node> iconFactory;

    MenuAction(String text, String accelerator, Supplier<Node> iconFactory) {
        this.text = text;
        this.accelerator = accelerator;
        this.iconFactory = iconFactory;
    }

    public String getText() { return text; }
    public String getAccelerator() { return accelerator; }
    public Node createIcon() {
        return iconFactory != null ? iconFactory.get() : null;
    }
}