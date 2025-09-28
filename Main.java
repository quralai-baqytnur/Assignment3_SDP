package assignment3;

public class Main {
    public static void main(String[] args) {
        Gallery gallery = new Gallery();
        ViewItem p1 = new JpgPhoto("portrait.jpg");
        ViewItem p2 = new JpgPhoto("landscape.jpg");
        PngImage logoPng = new PngImage("logo.png");
        ViewItem logoAdapted = new PngToJpgAdapter(logoPng);
        gallery.show(p1);
        gallery.show(p2);
        gallery.show(logoAdapted);
        gallery.printStats();
    }
}
