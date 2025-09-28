package assignment3;

public class PngImage {
    private final String fileName;
    public PngImage(String fileName) {
        this.fileName = fileName;
    }
    public String getFileName() { return fileName; }
    public void renderPng() {
        System.out.println("Rendering PNG: " + fileName);
    }
}
