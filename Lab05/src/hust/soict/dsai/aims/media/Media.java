package hust.soict.dsai.aims.media;

import java.util.Comparator;
import java.util.Objects;

public abstract class Media {
    private int id;
    private String title;
    private String category;
    private float cost;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new Comparator<Media>() {
        @Override
        public int compare(Media m1, Media m2) {
            String t1 = (m1 == null || m1.getTitle() == null) ? "" : m1.getTitle();
            String t2 = (m2 == null || m2.getTitle() == null) ? "" : m2.getTitle();

            int titleCmp = t1.compareToIgnoreCase(t2);
            if (titleCmp != 0) return titleCmp;

            float c1 = (m1 == null) ? 0.0f : m1.getCost();
            float c2 = (m2 == null) ? 0.0f : m2.getCost();
            return Float.compare(c2, c1);
        }
    };

    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new Comparator<Media>() {
        @Override
        public int compare(Media m1, Media m2) {
            float c1 = (m1 == null) ? 0.0f : m1.getCost();
            float c2 = (m2 == null) ? 0.0f : m2.getCost();

            int costCmp = Float.compare(c2, c1);
            if (costCmp != 0) return costCmp;

            String t1 = (m1 == null || m1.getTitle() == null) ? "" : m1.getTitle();
            String t2 = (m2 == null || m2.getTitle() == null) ? "" : m2.getTitle();
            return t1.compareToIgnoreCase(t2);
        }
    };

    public Media() {}

    public Media(int id, String title, String category, float cost) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public boolean isMatch(String title) {
        if (title == null || this.title == null) return false;
        String key = title.trim().toLowerCase();
        if (key.isEmpty()) return false;
        return this.title.toLowerCase().contains(key);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Media)) return false;
        Media other = (Media) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Media - " + id + " - " + title + " - " + category + ": " + cost + " $";
    }
}
