package org.example.musicscorebuilder;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.prefs.Preferences;

public final class PreferencesService {
    private static final String PREF_SONGBOOK_DIR = "songbook_folder_path";
    private static final Preferences prefs = Preferences.userNodeForPackage(PreferencesService.class);

    private PreferencesService() {}

    public static void saveSongbookDirectory(Path directory) {
        if (directory != null) {
            prefs.put(PREF_SONGBOOK_DIR, directory.toAbsolutePath().normalize().toString());
        }
    }

    public static Optional<Path> getSongbookDirectory() {
        String savedPath = prefs.get(PREF_SONGBOOK_DIR, null);
        if (savedPath == null || savedPath.isBlank()) {
            return Optional.empty();
        }

        Path path = Path.of(savedPath);
        if (Files.exists(path) && Files.isDirectory(path)) {
            return Optional.of(path);
        }

        return Optional.empty();
    }
}