package behavioral.iterator;

/**
 * DEMO - Minh họa Iterator Pattern
 *
 * Chạy class này để thấy:
 * 1. Duyệt playlist tuần tự (từ đầu đến cuối)
 * 2. Duyệt playlist ngược (từ cuối lên đầu)
 * 3. Client không cần biết playlist dùng ArrayList hay LinkedList bên trong
 */
public class IteratorDemo {

    /** Hàm phát nhạc - chỉ dùng MusicIterator, không biết cấu trúc bên trong */
    static void playAll(MusicIterator iterator, String mode) {
        System.out.println("  Chế độ: " + mode);
        int track = 1;
        while (iterator.hasNext()) {
            Song song = iterator.next();
            System.out.println("  " + track + ". " + song);
            track++;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== ITERATOR PATTERN DEMO ===\n");

        // Tạo playlist
        Playlist playlist = new Playlist("Nhạc Việt Hay Nhất");
        playlist.addSong(new Song("Có Chắc Yêu Là Đây", "Sơn Tùng MTP", 234));
        playlist.addSong(new Song("Hãy Trao Cho Anh", "Sơn Tùng MTP", 267));
        playlist.addSong(new Song("See Tình", "Hoàng Thùy Linh", 198));
        playlist.addSong(new Song("Waiting For You", "MONO", 245));

        System.out.println("Playlist: " + playlist.getName()
                + " (" + playlist.size() + " bài)\n");

        // Duyệt tuần tự
        System.out.println("--- Phát tuần tự ---");
        MusicIterator seqIterator = playlist.createSequentialIterator();
        playAll(seqIterator, "Tuần tự");

        // Duyệt ngược
        System.out.println("\n--- Phát ngược ---");
        MusicIterator revIterator = playlist.createReverseIterator();
        playAll(revIterator, "Ngược");
    }
}
