package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<>();

    public CompactDisc() {
        super();
    }

    public CompactDisc(int id, String title, String category, float cost, String director, int length, String artist) {
        super(id, title, category, cost, director, length);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track) {
        if (track == null) return;
        if (!tracks.contains(track)) tracks.add(track);
    }

    public void removeTrack(Track track) {
        if (track == null) return;
        tracks.remove(track);
    }

    // CD length = sum of track lengths
    @Override
    public int getLength() {
        int total = 0;
        for (Track t : tracks) total += t.getLength();
        return total;
    }

    @Override
    public void play() {
        System.out.println("Playing CD: " + getTitle());
        System.out.println("CD length: " + getLength());
        for (Track t : tracks) t.play();
    }

    @Override
    public String toString() {
        return "CD - " + getId() + " - " + getTitle() + " - " + getCategory()
                + " - " + artist + " - " + getLength() + ": " + getCost() + " $";
    }
}
