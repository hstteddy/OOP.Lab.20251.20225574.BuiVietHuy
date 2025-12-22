package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class Book extends Media {
    private ArrayList<String> authors = new ArrayList<>();

    public Book() {
        super();
    }

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }

    public ArrayList<String> getAuthors() {
        return authors;
    }

    public void addAuthor(String authorName) {
        if (authorName == null) return;
        String a = authorName.trim();
        if (a.isEmpty()) return;
        if (!authors.contains(a)) authors.add(a);
    }

    public void removeAuthor(String authorName) {
        if (authorName == null) return;
        authors.remove(authorName.trim());
    }

    @Override
    public String toString() {
        return "Book - " + getId() + " - " + getTitle() + " - " + getCategory()
                + " - " + authors + ": " + getCost() + " $";
    }
}
