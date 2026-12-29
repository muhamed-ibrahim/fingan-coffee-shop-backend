package com.coffee.fingan.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.UUID;

@Service
public class FileStorageService {
    private final Path root;

    public FileStorageService(@Value("${app.upload-dir}")  String path) {
        root = Path.of(path).toAbsolutePath().normalize();
    }

    public String uploadImage(String base64,String folder) {
        if (base64 == null ||base64.isEmpty())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Image is required.");

        try {


            if (base64.startsWith("data:image/")) {
                int commaIndex = base64.indexOf(",");
                if (commaIndex == -1)
                    throw new IllegalArgumentException("Invalid Base64 image");
                base64 = base64.substring(commaIndex + 1);

            }
            byte[] imageBytes = Base64.getDecoder().decode(base64);

            if (imageBytes.length > 5 * 1024 * 1024)
                throw new ResponseStatusException(
                        HttpStatus.PAYLOAD_TOO_LARGE, "Image size must not exceed 5MB."
                );


            String name = UUID.randomUUID() + "." + detectExtension(imageBytes);

            Path dir = root.resolve(folder).normalize();
            if (!dir.startsWith(root)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Invalid folder path."
                );
            }
            Files.createDirectories(dir);

            Path target = dir.resolve(name).normalize();

            if (!target.startsWith(dir))
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Invalid file path."
                );



            Files.write(target, imageBytes);

            return name;
        }catch (IllegalArgumentException  e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid image format.", e
            );
        }catch (IOException e) {
            throw new UncheckedIOException("Could not store file", e);
        }
    }

    public void delete(String folder, String name) {
        if (name == null || name.isBlank()) return;

        Path target = root.resolve(folder).resolve(name).normalize();
        try {
            Files.deleteIfExists(target);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not delete file", e);
        }
    }


    public String getImagePathLocation(String folder, String name) {
        if(name == null || name.isBlank()) return null;
        return ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/uploads/" + folder + "/" + name).toUriString();
    }


    // Decide the type from the first bytes of the file, not from the client's name or header.
    private String detectExtension(byte[] h) {
        if (h.length >= 3 && (h[0] & 0xFF) == 0xFF && (h[1] & 0xFF) == 0xD8 && (h[2] & 0xFF) == 0xFF) {
            return "jpg";
        }
        if (h.length >= 4 && (h[0] & 0xFF) == 0x89 && h[1] == 'P' && h[2] == 'N' && h[3] == 'G') {
            return "png";
        }
        if (h.length >= 12 && h[0] == 'R' && h[1] == 'I' && h[2] == 'F' && h[3] == 'F'
                && h[8] == 'W' && h[9] == 'E' && h[10] == 'B' && h[11] == 'P') {
            return "webp";
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Only JPEG, PNG or WebP images are allowed");
    }

}
