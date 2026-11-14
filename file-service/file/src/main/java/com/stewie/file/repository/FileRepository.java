package com.stewie.file.repository;

import com.stewie.file.dto.FileInfo;
import com.stewie.file.entity.FileMgmt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;

@Repository
public class FileRepository {

    @Value("${app.file.storage-dir}")
    String storageDir;

    @Value("${app.file.download-prefix}")
    String urlPrefix;

    public FileInfo store(MultipartFile file) throws IOException {
        Path folder = Paths.get(storageDir);
        if (!Files.exists(folder)) {
            Files.createDirectories(folder);
        }

        String fileExtension = StringUtils.getFilenameExtension(file.getOriginalFilename());

        String fileName = Objects.isNull(fileExtension)
                ? UUID.randomUUID().toString()
                : UUID.randomUUID() + "." + fileExtension;

        Path filePath = folder.resolve(fileName).normalize().toAbsolutePath();

        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        return FileInfo.builder()
                .name(fileName)
                .path(filePath.toString())
                .size(file.getSize())
                .contentType(file.getContentType())
                .md5Checksum(DigestUtils.md5DigestAsHex(file.getInputStream()))
                .url(urlPrefix + fileName)
                .build();
    }

    public FileInfo storeBytes(byte[] fileData, String originalFilename, String contentType) throws IOException {
        Path folder = Paths.get(storageDir);
        if (!Files.exists(folder)) {
            Files.createDirectories(folder);
        }

        String fileExtension = StringUtils.getFilenameExtension(originalFilename);

        String fileName = Objects.isNull(fileExtension)
                ? UUID.randomUUID().toString()
                : UUID.randomUUID() + "." + fileExtension;

        Path filePath = folder.resolve(fileName).normalize().toAbsolutePath();

        Files.write(filePath, fileData);

        return FileInfo.builder()
                .name(fileName)
                .path(filePath.toString())
                .size((long) fileData.length)
                .contentType(contentType)
                .md5Checksum(DigestUtils.md5DigestAsHex(fileData))
                .url(urlPrefix + fileName)
                .build();
    }

    public void deleteFile(String fileName) throws IOException {
        Path folder = Paths.get(storageDir);
        Path filePath = folder.resolve(fileName).normalize().toAbsolutePath();
        requireGenericPath(filePath);
        Files.deleteIfExists(filePath);
    }

    public Resource read(FileMgmt fileMgmt) throws IOException {
        Path path = Path.of(fileMgmt.getPath()).toAbsolutePath().normalize();
        requireGenericPath(path);
        return new org.springframework.core.io.UrlResource(path.toUri());
    }

    private void requireGenericPath(Path path) throws IOException {
        Path root = Paths.get(storageDir).toAbsolutePath().normalize();
        if (!root.equals(path.getParent()) || Files.isSymbolicLink(path)
                || !root.toRealPath().equals(root)) throw new IOException("Invalid generic storage path");
    }

}
