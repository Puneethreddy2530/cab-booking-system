package frontend;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.HttpURLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

// Simple tile provider with local disk caching under %APPDATA%/CabBooking/tiles
public class TileProvider {
    private final Map<String, BufferedImage> cache = new ConcurrentHashMap<>();
    private final Path cacheDir;
    private final String tileUrlTemplate = "https://tile.openstreetmap.org/%d/%d/%d.png";

    public TileProvider() {
        String appdata = System.getenv("APPDATA");
        if (appdata == null || appdata.isEmpty()) appdata = System.getProperty("user.home");
        cacheDir = Path.of(appdata, "CabBooking", "tiles");
        try { Files.createDirectories(cacheDir); } catch (IOException ignored) {}
    }

    // Returns a tile image or null if not available yet
    public BufferedImage getTile(int z, int x, int y) {
        String key = z + "/" + x + "/" + y;
        if (cache.containsKey(key)) return cache.get(key);

        // check disk cache
        Path p = cacheDir.resolve(z + "_" + x + "_" + y + ".png");
        if (Files.exists(p)) {
            try {
                BufferedImage img = ImageIO.read(p.toFile());
                cache.put(key, img);
                return img;
            } catch (IOException ignored) {}
        }

        // fetch remote tile asynchronously (start background fetch and return null now)
        new Thread(() -> {
            try {
                String url = String.format(tileUrlTemplate, z, x, y);
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setRequestProperty("User-Agent", "CabBookingApp/1.0 (+https://example)");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                try (var is = conn.getInputStream()) {
                    BufferedImage img = ImageIO.read(is);
                    if (img != null) {
                        cache.put(key, img);
                        try { ImageIO.write(img, "png", p.toFile()); } catch (IOException ignored) {}
                    }
                }
            } catch (Exception ex) {
                // ignore fetch errors; tiles will remain missing until next attempt
            }
        }).start();

        return null;
    }
}
