/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.ui.command;

import ie.philb.album.AppEventBus;
import ie.philb.album.AppSession;
import ie.philb.album.Context;
import ie.philb.album.model.AlbumModel;
import ie.philb.album.model.PageGeometry;
import ie.philb.album.model.PageSize;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class DeletePageCommandTest {

    @Test
    void testExecuteWithNoPageSelectedDoesNothing() {
        AppSession session = new AppSession(new AppEventBus());
        Context context = new Context(null, session);

        AlbumModel albumModel = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        albumModel.addPage(0, PageGeometry.rectangle(2, 2));
        albumModel.addPage(1, PageGeometry.rectangle(2, 2));
        session.setAlbumModel(albumModel);

        // No page selected — session.getSelectedPageView() returns null
        assertEquals(null, session.getSelectedPageView());

        DeletePageCommand command = new DeletePageCommand(context);

        // Should return early without throwing (no dialog shown)
        assertDoesNotThrow(() -> command.execute());

        // Pages should be unchanged
        assertEquals(2, albumModel.getPages().size());
    }

    @Test
    void testConstructorNullContextThrows() {
        org.junit.jupiter.api.Assertions.assertThrows(NullPointerException.class, () -> {
            new DeletePageCommand(null);
        });
    }
}
