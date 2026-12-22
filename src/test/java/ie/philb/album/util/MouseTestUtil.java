/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.util;

/**
 *
 * @author philb
 */
import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;
import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;

public final class MouseTestUtil {

    public static void click(java.awt.Component c, int x, int y)
            throws InterruptedException, InvocationTargetException {
        SwingUtilities.invokeAndWait(() -> sendClick(c, x, y, 1));
    }

    public static void doubleClick(java.awt.Component c, int x, int y)
            throws InterruptedException, InvocationTargetException {
        SwingUtilities.invokeAndWait(() -> {
            sendClick(c, x, y, 1);
            sendClick(c, x, y, 2);
        });
    }

    private static void sendClick(java.awt.Component c, int x, int y, int count) {
        send(c, MouseEvent.MOUSE_PRESSED, InputEvent.BUTTON1_DOWN_MASK, x, y, count);
        send(c, MouseEvent.MOUSE_RELEASED, 0, x, y, count);
        send(c, MouseEvent.MOUSE_CLICKED, 0, x, y, count);
    }

    private static void send(java.awt.Component c, int id, int modifiers,
            int x, int y, int count) {
        c.dispatchEvent(new MouseEvent(
                c, id, System.currentTimeMillis(), modifiers,
                x, y, count, false, MouseEvent.BUTTON1));
    }
}
