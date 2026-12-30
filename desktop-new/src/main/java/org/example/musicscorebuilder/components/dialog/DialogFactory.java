package org.example.musicscorebuilder.components.dialog;

import javafx.scene.control.ButtonBar;
import javafx.stage.Window;
import org.example.musicscorebuilder.components.contextmenu.ContextMenuIcons;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class DialogFactory {
    private static final List<String> DEFAULT_STYLESHEETS = resolveStylesheets("/styles/dialog.css");

    private DialogFactory() {}

    private static List<String> resolveStylesheets(String... paths) {
        List<String> resolved = new ArrayList<>();
        for (String path : paths) {
            URL url = DialogFactory.class.getResource(path);
            if (url != null) {
                resolved.add(url.toExternalForm());
            } else {
                System.err.println("Nie znaleziono pliku " + path);
            }
        }
        return List.copyOf(resolved);
    }

    private static <T extends BaseCustomDialog<T, ?>> T configure(T dialog, Window owner) {
        return dialog
                .setOwner(owner)
                .setStylesheets(DEFAULT_STYLESHEETS);
    }

    public static Optional<String> showInput(
            Window owner,
            String title,
            String header,
            String content,
            String prompt,
            String confirmLabel
    ) {
        return configure(new CustomInputDialog(), owner)
                .setTitle(title)
                .setHeader(header)
                .setContent(content)
                .setPromptText(prompt)
                .setConfirmButton(confirmLabel, null)
                .setCancelButton("Anuluj", null)
                .showAndWait();
    }

    public static Optional<String> showInput(
            Window owner,
            String title,
            String header,
            String content,
            String prompt,
            String defaultValue,
            String confirmLabel
    ) {
        return configure(new CustomInputDialog(), owner)
                .setTitle(title)
                .setHeader(header)
                .setContent(content)
                .setPromptText(prompt)
                .setDefaultValue(defaultValue)
                .setConfirmButton(confirmLabel, null)
                .setCancelButton("Anuluj", null)
                .showAndWait();
    }

    public static boolean showDeleteConfirmation(Window owner, String itemName) {
        return configure(new CustomConfirmationDialog(), owner)
                .setTitle("Potwierdzenie usunięcia")
                .setHeader("Czy na pewno chcesz usunąć „" + itemName + "”?")
                .setContent("Tej operacji nie można cofnąć.")
                .setIconSvg(DialogIcons.DELETE_SVG, "#dc2626")
                .setConfirmButton("Usuń", null)
                .setCancelButton("Anuluj", null)
                .showAndWait()
                .filter(btn -> btn.getButtonData() == ButtonBar.ButtonData.OK_DONE)
                .isPresent();
    }

    public static void showProperties(Window owner, String header, String message) {
        configure(new CustomConfirmationDialog(), owner)
                .setTitle("Właściwości")
                .setHeader(header)
                .setContent(message)
                .setIconSvg(ContextMenuIcons.properties().getContent(), "#2563eb")
                .setConfirmButton("OK", null)
                .showAndWait();
    }

    public static void showError(Window owner, String header, String message) {
        configure(new CustomConfirmationDialog(), owner)
                .setTitle("Błąd")
                .setHeader(header)
                .setContent(message)
                .setIconSvg(DialogIcons.ERROR_SVG, "#dc2626")
                .setConfirmButton("OK", null)
                .showAndWait();
    }
}