package assignment3;

public class JpgPhoto implements ViewItem {
    private final String name;
    public JpgPhoto(String name) {
        this.name = name;
    }
    @Override public String getName() { return name; }
    @Override
    public void display() {
        System.out.println("Displaying JPG: " + name);
    }
}
