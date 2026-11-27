import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SongDownloader d = new SongDownloader(«https://nmuz.net/load/1e25cd9be70f477d.mp3», «track.mp3»);
        d.start();
        d.join();
    }
}

class SongDownloader extends Thread {
    private String url;
    private String file;

    SongDownloader(String url, String file) {
        this.url = url;
        this.file = file;
    }

    @Override
    public void run() {
        System.out.println(«Скачивание началось, ждите...»);
        try {
            InputStream in = new URL(url).openStream();
            BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
            byte[] part = new byte[2048];
            int len;
            while ((len = in.read(part)) > 0) {
                out.write(part, 0, len);
            }
            in.close();
            out.close();
            System.out.println(«Файл « + file + « скачан»);
        } catch (Exception e) {
            System.out.println(«Ошибка скачивания: « + e.getMessage());
        }
    }
}
