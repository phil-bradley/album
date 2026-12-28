/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.io;

import ie.philb.album.metadata.ImageMetaData;
import java.awt.image.BufferedImage;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class ThumbnailTest {

    @Test
    void testConstructorWithNameAndImage() {
        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        Thumbnail thumbnail = new Thumbnail("test.jpg", image);

        assertEquals("test.jpg", thumbnail.getName());
        assertSame(image, thumbnail.getBufferedImage());
        assertNotNull(thumbnail.getImageMetaData());
    }

    @Test
    void testConstructorWithNameImageAndMetadata() {
        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        ImageMetaData metadata = new ImageMetaData();
        Thumbnail thumbnail = new Thumbnail("test.jpg", image, metadata);

        assertEquals("test.jpg", thumbnail.getName());
        assertSame(image, thumbnail.getBufferedImage());
        assertSame(metadata, thumbnail.getImageMetaData());
    }
}
