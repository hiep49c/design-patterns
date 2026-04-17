package behavioral.iterator;

/** Iterator Interface - Duyệt qua danh sách bài hát */
public interface MusicIterator {
    boolean hasNext();
    Song next();
    void reset();
}
