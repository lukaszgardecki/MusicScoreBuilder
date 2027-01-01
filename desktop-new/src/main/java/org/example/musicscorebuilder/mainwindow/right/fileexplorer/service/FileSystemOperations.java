package org.example.musicscorebuilder.mainwindow.right.fileexplorer.service;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.stream.Stream;

public final class FileSystemOperations {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    private FileSystemOperations() {}

    public static Path createDirectory(Path parentDir, String name) throws IOException {
        return Files.createDirectory(parentDir.resolve(name.trim()));
    }

    public static Path createFile(Path parentDir, String name) throws IOException {
        return Files.createFile(parentDir.resolve(name.trim()));
    }

    public static Path rename(Path target, String newName) throws IOException {
        String currentName = target.getFileName().toString();
        String trimmed = newName.trim();
        if (trimmed.isEmpty() || trimmed.equals(currentName)) {
            return null;
        }

        Path destination = target.resolveSibling(trimmed);
        if (Files.exists(destination)) {
            throw new FileAlreadyExistsException(
                    "Element o nazwie „" + trimmed + "” już istnieje."
            );
        }

        return Files.move(target, destination);
    }

    public static Path resolveTargetDirectory(Path selectedPath, Path rootDirectory) {
        if (rootDirectory == null) {
            return null;
        }
        if (selectedPath == null) {
            return rootDirectory;
        }
        return Files.isDirectory(selectedPath) ? selectedPath : selectedPath.getParent();
    }

    public static boolean exists(Path path) {
        return path != null && Files.exists(path);
    }

    public static boolean isDirectory(Path path) {
        return path != null && Files.isDirectory(path);
    }

    public static Path copy(Path source, Path targetDir) throws IOException {
        Path destination = targetDir.resolve(source.getFileName());
        if (Files.exists(destination)) {
            destination = resolveCopyPath(targetDir, source);
        }
        copyRecursively(source, destination);
        return destination;
    }

    public static Path move(Path source, Path targetDir) throws IOException {
        Path destination = targetDir.resolve(source.getFileName());
        if (destination.equals(source)) {
            return source;
        }
        destination = resolveConflictOrCopyName(destination);
        Files.move(source, destination);
        return destination;
    }

    public static Path duplicate(Path source) throws IOException {
        Path parentDir = source.getParent();
        if (parentDir == null) {
            return source;
        }
        Path destination = resolveCopyPath(parentDir, source);
        copyRecursively(source, destination);
        return destination;
    }

    public static boolean isMovingIntoSelf(Path source, Path targetDir) {
        return Files.isDirectory(source) && targetDir.startsWith(source);
    }

    public static void copyRecursively(Path source, Path target) throws IOException {
        if (Files.isDirectory(source)) {
            Files.walkFileTree(source, new SimpleFileVisitor<>() {
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    Files.createDirectories(target.resolve(source.relativize(dir)));
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Files.copy(
                            file,
                            target.resolve(source.relativize(file)),
                            StandardCopyOption.REPLACE_EXISTING,
                            StandardCopyOption.COPY_ATTRIBUTES
                    );
                    return FileVisitResult.CONTINUE;
                }
            });
        } else {
            Files.copy(
                    source,
                    target,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.COPY_ATTRIBUTES
            );
        }
    }

    public static void deleteRecursively(Path path) throws IOException {
        if (Files.isDirectory(path)) {
            try (Stream<Path> walk = Files.walk(path)) {
                walk.sorted(Comparator.reverseOrder())
                        .forEach(p -> {
                            try {
                                Files.delete(p);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        });
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException io) {
                    throw io;
                }
                throw e;
            }
        } else {
            Files.delete(path);
        }
    }

    public static Path resolveCopyPath(Path targetDir, Path source) {
        String fullName = source.getFileName().toString();
        boolean isDir = Files.isDirectory(source);

        String baseName = fullName;
        String extension = "";
        if (!isDir) {
            int dotIndex = fullName.lastIndexOf('.');
            if (dotIndex > 0) {
                baseName = fullName.substring(0, dotIndex);
                extension = fullName.substring(dotIndex);
            }
        }

        int counter = 1;
        Path candidate;
        do {
            candidate = targetDir.resolve(baseName + " - kopia " + counter + extension);
            counter++;
        } while (Files.exists(candidate));

        return candidate;
    }

    public static Path resolveConflictOrCopyName(Path destination) {
        if (!Files.exists(destination)) {
            return destination;
        }
        return resolveCopyPath(destination.getParent(), destination);
    }

    public static String formatPropertiesInfo(Path path) throws IOException {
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