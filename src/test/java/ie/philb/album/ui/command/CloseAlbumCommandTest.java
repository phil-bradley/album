/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.ui.command;

import ie.philb.album.AppEventBus;
import ie.philb.album.AppSession;
import ie.philb.album.Context;
import ie.philb.album.model.AlbumModel;
import ie.philb.album.model.PageSize;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class CloseAlbumCommandTest {

    @Test
    void testExecuteWithNullAlbumModelDoesNothing() {
        AppSession session = new AppSession(new AppEventBus());
        Context context = new Context(null, session);

        // No album model set — session.getAlbumModel() returns null
        assertNull(session.getAlbumModel());

        CloseAlbumCommand command = new CloseAlbumCommand(context);

        // Should return early without throwing (no dialog shown)
        assertDoesNotThrow(() -> command.execute());
        assertNull(session.getAlbumModel());
    }

    @Test
    void testConstructorNullContextThrows() {
        org.junit.jupiter.api.Assertions.assertThrows(NullPointerException.class, () -> {
            new CloseAlbumCommand(null);
        });
    }
}
