package assignment3;

public class Gallery {
    private int shownCount = 0;
    public void show(ViewItem item) {
        System.out.println("Open: " + item.getName());
        item.display();
        shownCount++;
    }
    public void printStats() {
        System.out.println("Shown items: " + shownCount);
    }
}
