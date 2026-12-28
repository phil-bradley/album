/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.ui.command;

import ie.philb.album.AppEventBus;
import ie.philb.album.AppSession;
import ie.philb.album.ApplicationListener;
import ie.philb.album.Context;
import ie.philb.album.util.FileUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class HomeCommandTest {

    @Test
    void testExecuteFiresBrowseLocationUpdated() {
        AppEventBus eventBus = new AppEventBus();
        AppSession session = new AppSession(eventBus);
        Context context = new Context(null, session);

        AtomicReference<File> browsedLocation = new AtomicReference<>();
        eventBus.addListener(new ApplicationListener() {
            @Override
            public void browseLocationUpdated(File file) {
                browsedLocation.set(file);
            }
        });

        HomeCommand command = new HomeCommand(context);
        command.execute();

        File expectedHome = FileUtils.getHomeDirectory();
        assertNotNull(browsedLocation.get());
        assertEquals(expectedHome, browsedLocation.get());
    }

    @Test
    void testConstructorNullContextThrows() {
        org.junit.jupiter.api.Assertions.assertThrows(NullPointerException.class, () -> {
            new HomeCommand(null);
        });
    }
}
