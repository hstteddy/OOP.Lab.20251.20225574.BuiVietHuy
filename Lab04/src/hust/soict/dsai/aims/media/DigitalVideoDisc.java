package hust.soict.dsai.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nbDigitalVideoDiscs = 0;

    private static int nextId() {
        return ++nbDigitalVideoDiscs;
    }

    public DigitalVideoDisc() {
        super(nextId(), null, null, 0.0f, null, 0);
    }

    public DigitalVideoDisc(String title) {
        super(nextId(), title, null, 0.0f, null, 0);
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        super(nextId(), title, category, cost, null, 0);
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(nextId(), title, category, cost, director, length);
    }

    public boolean isMatch(String title) {
        if (title == null || getTitle() == null) return false;
        return getTitle().toLowerCase().contains(title.toLowerCase());
    }

    @Override
    public void play() {
        if (getLength() <= 0) {
            System.out.println("Cannot play DVD: " + getTitle());
            return;
        }
        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }

    @Override
    public String toString() {
        return "DVD - " + getId() + " - " + getTitle() + " - " + getCategory()
                + " - " + getDirector() + " - " + getLength() + ": " + getCost() + " $";
    }
}
