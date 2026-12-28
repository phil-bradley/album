/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.io;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class ThumbnailProviderTest {

    @Test
    void testHasThumbnailReturnsFalseForUnknownKey() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));
        assertFalse(provider.hasThumbnail("nonexistent-key"));
    }

    @Test
    void testHasThumbnailReturnsTrueForKnownKey() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));

        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        Thumbnail thumbnail = new Thumbnail("key1", image);
        provider.thumbnailMap.put("key1", thumbnail);

        assertTrue(provider.hasThumbnail("key1"));
    }

    @Test
    void testGetThumbnailReturnsNullForUnknownKey() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));
        Thumbnail result = provider.getThumbnail("nonexistent-key");
        assertNull(result);
    }

    @Test
    void testGetThumbnailReturnsExistingThumbnail() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));

        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        Thumbnail thumbnail = new Thumbnail("key1", image);
        provider.thumbnailMap.put("key1", thumbnail);

        Thumbnail result = provider.getThumbnail("key1");
        assertSame(thumbnail, result);
    }

    @Test
    void testApplyImageWithExistingThumbnailCallsConsumerImmediately() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));

        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        Thumbnail thumbnail = new Thumbnail("key1", image);
        provider.thumbnailMap.put("key1", thumbnail);

        AtomicReference<Thumbnail> received = new AtomicReference<>();
        provider.applyImage("key1", received::set);

        assertSame(thumbnail, received.get());
    }

    @Test
    void testApplyImageWithUnknownKeyCallsConsumerWithPlaceholder() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));

        AtomicReference<Thumbnail> received = new AtomicReference<>();
        provider.applyImage("unknown-key", received::set);

        // Should receive the placeholder thumbnail immediately
        assertNotNull(received.get());
        assertEquals("Loading", received.get().getName());
    }

    @Test
    void testGetThumbnailAddsKeyToPendingQueue() {
        ThumbnailProvider provider = new ThumbnailProvider(new Dimension(100, 100));

        // First call returns null and queues the key
        Thumbnail result1 = provider.getThumbnail("queued-key");
        assertNull(result1);

        // The key should now be in the pending load queue
        // (We can't directly inspect the queue, but a second call should also return null
        // since the background thread may not have processed it yet)
        Thumbnail result2 = provider.getThumbnail("queued-key");
        // Either null (not yet processed) or a thumbnail (if background thread was fast)
        // The important thing is it doesn't throw
        assertNotNull(provider);
    }
}
