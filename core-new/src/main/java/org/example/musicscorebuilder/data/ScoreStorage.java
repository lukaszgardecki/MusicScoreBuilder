package org.example.musicscorebuilder.data;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.musicscorebuilder.music.Score;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class ScoreStorage {
    public static final String JSON_EXTENSION = ".json";
    public static final String GZ_EXTENSION = ".json.gz";
    private static final String DEFAULT_TITLE = "utwor";
    private static final String FILE_NAME_FORMAT = "%s_%s" + JSON_EXTENSION;

    private final ObjectMapper mapper;

    public ScoreStorage() {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.mapper.setSerializationInclusion(JsonInclude.Include.NON_DEFAULT);
        this.mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public static boolean isScoreFile(Path path) {
        if (path == null || !Files.isRegularFile(path)) {
            return false;
        }
        String name = path.getFileName().toString().toLowerCase();
        return name.endsWith(JSON_EXTENSION) || name.endsWith(GZ_EXTENSION);
    }

    public static boolean isGzipCompressed(Path path) {
        if (path == null || !Files.isRegularFile(path) || !Files.isReadable(path)) {
            return false;
        }
        try (InputStream in = Files.newInputStream(path)) {
            byte[] magic = new byte[2];
            int read = in.read(magic);
            return read == 2 && magic[0] == (byte) 0x1F && magic[1] == (byte) 0x8B;
        } catch (IOException e) {
            return false;
        }
    }

    public Path resolveTargetFile(Score score, Path directory) {
        String rawTitle = score.getTitle();
        String formattedTitle = (rawTitle != null && !rawTitle.isBlank())
                ? rawTitle.trim().replaceAll(" ", "-")
                : DEFAULT_TITLE;

        String fileName = String.format(FILE_NAME_FORMAT, score.getNumberNew(), formattedTitle);
        return directory.resolve(fileName);
    }

    public String toJsonString(Score score) {
        if (score == null) {
            return "";
        }
        try {
            return mapper.writeValueAsString(score);
        } catch (JsonProcessingException e) {
            return "";
        }
    }

    public void save(Score score, Path file) throws IOException {
        boolean compress = file.getFileName().toString().toLowerCase().endsWith(GZ_EXTENSION);
        save(score, file, compress);
    }

    public void save(Score score, Path file, boolean compress) throws IOException {
        try (OutputStream out = Files.newOutputStream(file)) {
            if (compress) {
                try (GZIPOutputStream gzipOut = new GZIPOutputStream(out)) {
                    mapper.writeValue(gzipOut, score);
                }
            } else {
                mapper.writeValue(out, score);
            }
        }
    }

    public Score load(Path file) throws IOException {
        if (file == null || !Files.isRegularFile(file)) {
            throw new IOException("Plik nie istnieje: " + file);
        }

        boolean compressed = isGzipCompressed(file);
        try (InputStream in = Files.newInputStream(file)) {
            if (compressed) {
                try (GZIPInputStream gzipIn = new GZIPInputStream(in)) {
                    return mapper.readValue(gzipIn, Score.class);
                }
            } else {
                return mapper.readValue(in, Score.class);
            }
        }
    }

    public Score load(InputStream inputStream) throws IOException {
        return mapper.readValue(inputStream, Score.class);
    }
}