package assignment3;

public class PngToJpgAdapter implements ViewItem {
    private final PngImage png;
    public PngToJpgAdapter(PngImage png) {
        this.png = png;
    }
    @Override
    public String getName() {
        return png.getFileName().replace(".png", ".jpg (via adapter)");
    }
    @Override
    public void display() {
        png.renderPng();
    }
}
