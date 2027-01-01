package org.example.musicscorebuilder.mainwindow.right.fileexplorer.service;

import javafx.stage.Window;
import org.example.musicscorebuilder.components.dialog.DialogFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public final class SystemPropertiesLauncher {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    private SystemPropertiesLauncher() {}

    public static void show(Path path, Window owner) {
        if (path == null || !Files.exists(path)) return;

        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("win") && openWindowsPropertiesDialog(path)) {
            return;
        }

        showFallbackDialog(path, owner);
    }

    private static boolean openWindowsPropertiesDialog(Path path) {
        try {
            Path abs = path.toAbsolutePath().normalize();
            String escapedParent = abs.getParent() != null
                    ? abs.getParent().toString().replace("'", "''")
                    : "";
            String escapedName = abs.getFileName() != null
                    ? abs.getFileName().toString().replace("'", "''")
                    : "";

            String title = escapedName.isEmpty() ? abs.toString().replace("'", "''") : escapedName;
            String waitLoop =
                    " $w = New-Object -ComObject WScript.Shell; " +
                            " $title = '" + title + "'; " +
                            " Start-Sleep -Milliseconds 400; " +
                            " while ($w.AppActivate('Właściwości: ' + $title) -or $w.AppActivate($title + ' Properties')) { " +
                            "     Start-Sleep -Milliseconds 300; " +
                            " }";

            String script = escapedParent.isEmpty()
                    ? String.format(
                    "$s = New-Object -ComObject Shell.Application; " +
                            "$s.NameSpace('%s').Self.InvokeVerb('properties');%s",
                    abs.toString().replace("'", "''"), waitLoop
            )
                    : String.format(
                    "$s = New-Object -ComObject Shell.Application; " +
                            "$f = $s.NameSpace('%s'); " +
                            "$i = $f.ParseName('%s'); " +
                            "$i.InvokeVerb('properties');%s",
                    escapedParent, escapedName, waitLoop
            );

            new ProcessBuilder("powershell.exe", "-NoProfile", "-WindowStyle", "Hidden", "-Command", script)
                    .start();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static void showFallbackDialog(Path path, Window owner) {
        try {
            String name = path.getFileName() != null ? path.getFileName().toString() : path.toString();
            String info = formatPropertiesInfo(path);
            DialogFactory.showProperties(owner, name, info);
        } catch (IOException e) {
            DialogFactory.showError(owner, "Błąd", "Nie udało się odczytać właściwości: " + e.getMessage());
        }
    }

    private static String formatPropertiesInfo(Path path) throws IOException {
        BasicFileAttributes attrs = Files.readAttributes(path, BasicFileAttributes.class);
        boolean isDir = attrs.isDirectory();
        String name = path.getFileName() != null ? path.getFileName().toString() : path.toString();

        return String.format(
                "Nazwa: %s%nTyp: %s%nŚcieżka: %s%nRozmiar: %s%nUtworzono: %s%nZmodyfikowano: %s",
                name,
                isDir ? "Folder" : "Plik",
                path.toAbsolutePath(),
                isDir ? "—" : attrs.size() + " bajtów",
                DATE_FORMATTER.format(attrs.creationTime().toInstant()),
                DATE_FORMATTER.format(attrs.lastModifiedTime().toInstant())
        );
    }
}