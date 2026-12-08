package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/** Virtual proxy for {@link RealImage}: loads the real image lazily on the first display. */
public class ProxyImage implements MyImage {
    private final Path path;
    private RealImage realImage;

    public ProxyImage(Path path) {
        if (path == null) {
            throw new IllegalArgumentException("Image path must not be null");
        }
        this.path = path;
    }

    @Override
    public String display() {
        if (realImage == null) {
            realImage = new RealImage(path);
        }
        return realImage.display();
    }
}
