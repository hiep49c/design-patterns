package behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * Collection - Playlist nhạc
 *
 * Lưu trữ bài hát bên trong (cấu trúc nội bộ là ArrayList).
 * Cung cấp các Iterator khác nhau để duyệt.
 */
public class Playlist {

    private final String name;
    private final List<Song> songs = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public int size() {
        return songs.size();
    }

    public String getName() {
        return name;
    }

    /** Iterator duyệt tuần tự */
    public MusicIterator createSequentialIterator() {
        return new SequentialIterator();
    }

    /** Iterator duyệt ngược */
    public MusicIterator createReverseIterator() {
        return new ReverseIterator();
    }

    // ========================================================================
    // Concrete Iterators - Inner classes (truy cập được songs)
    // ========================================================================

    /** Duyệt tuần tự từ đầu đến cuối */
    private class SequentialIterator implements MusicIterator {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < songs.size();
        }

        @Override
        public Song next() {
            return songs.get(currentIndex++);
        }

        @Override
        public void reset() {
            currentIndex = 0;
        }
    }

    /** Duyệt ngược từ cuối lên đầu */
    private class ReverseIterator implements MusicIterator {
        private int currentIndex = songs.size() - 1;

        @Override
        public boolean hasNext() {
            return currentIndex >= 0;
        }

        @Override
        public Song next() {
            return songs.get(currentIndex--);
        }

        @Override
        public void reset() {
            currentIndex = songs.size() - 1;
        }
    }
}
