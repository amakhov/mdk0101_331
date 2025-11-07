package collections;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Objects;

class TitleComparator implements Comparator<Magazine> {

    @Override
    public int compare(Magazine o1, Magazine o2) {
        return o1.getTitle().compareTo(o2.getTitle());
    }
}

class PicturesCountComparator implements Comparator<Magazine>{

    @Override
    public int compare(Magazine o1, Magazine o2) {
        return o1.getPageCount() - o2.getPageCount();
    }
}

public class Magazine {
    private String title;
    private int pageCount;
    private HashSet<String> pictures;

    public Magazine(String title, int pageCount, HashSet<String> pictures) {
        this.title = title;
        this.pageCount = pageCount;
        this.pictures = pictures;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public HashSet<String> getPictures() {
        return pictures;
    }

    public void setPictures(HashSet<String> pictures) {
        this.pictures = pictures;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if ( o == null || getClass() != o.getClass()) return false;

        Magazine magazine = (Magazine) o;
        if(pageCount != magazine.pageCount) return false;
        if(title != magazine.title) return false;
        return true;

    }


}
