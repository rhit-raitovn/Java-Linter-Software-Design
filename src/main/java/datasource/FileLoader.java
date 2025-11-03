package datasource;

import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;

public class FileLoader {
    private String path;

    public FileLoader(String path) {
        this.path = path;
    }

    public List<byte[]> loadClassBytes(){
        List<File> files = this.loadFiles(".class");
        List<byte[]> bytes = new ArrayList<>();
        for (File file : files) {
            try {
                bytes.add(Files.readAllBytes(file.toPath()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return bytes;
    }

    /**
     * Loads and returns all files in the specified directory that have the given extension.
     *
     * @param extension The file extension to filter by (e.g., ".class").
     * @return A list of matching File objects.
     */
    private List<File> loadFiles(String extension) {
        List<File> files = new ArrayList<>();
        File dir = new File(path);
        if(dir.exists() && dir.isDirectory()) {
            File[] fileArray = dir.listFiles();
            if(fileArray != null) {
                for(File file : fileArray) {
                    if(file.isFile() && file.getName().endsWith(extension)) {
                        files.add(file);
                    }
                    if(file.isDirectory()) {
                        files.addAll(new FileLoader(file.getAbsolutePath()).loadFiles(extension));
                    }
                }
            }
        } else {
            System.err.println("Directory does not exist: " + path);
        }
        return files;
    }

    /**
     * Reads the contents of the given file as a byte array.
     *
     * @param file The file to read.
     * @return The file's contents as a byte array.
     * @throws IOException if an I/O error occurs.
     */
    public byte[] readFile(File file) throws IOException {
        return Files.readAllBytes(file.toPath());
    }
}
