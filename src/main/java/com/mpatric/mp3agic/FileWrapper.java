package com.mpatric.mp3agic;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class FileWrapper {

  protected Path path;
  protected long length;
  protected long lastModified;

  protected FileWrapper() {
  }

  public FileWrapper(String filename) throws IOException {
    this.path = Paths.get(Objects.requireNonNull(filename, "filename"));
    init();
  }

  public FileWrapper(File file) throws IOException {
    this.path = Objects.requireNonNull(file, "file").toPath();
    init();
  }

  public FileWrapper(Path path) throws IOException {
    this.path = Objects.requireNonNull(path, "path");
    init();
  }

  public String getFilename() {
    return path.toString();
  }

  public Path getPath() {
    return path;
  }

  public long getLength() {
    return length;
  }

  public long getLastModified() {
    return lastModified;
  }

  private void init() throws IOException {
    if (!Files.exists(path)) throw new FileNotFoundException("File not found " + path);
    if (!Files.isReadable(path)) throw new IOException("File not readable");
    length = Files.size(path);
    lastModified = Files.getLastModifiedTime(path).to(TimeUnit.MILLISECONDS);
  }
}
