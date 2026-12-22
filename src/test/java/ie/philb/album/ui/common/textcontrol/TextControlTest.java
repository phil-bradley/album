/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ie.philb.album.ui.common.textcontrol;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class TextControlTest {

    private TextControlModel model = new TextControlModel();
    private TextControl textControl = new TextControl(model);

    @Test
    public void givenSetPreviewMode_whenGetPreviewMode_expectTrue() {
        textControl.setPreviewMode(true);
        assertTrue(textControl.isPreviewMode());
    }

    @Test
    public void givenUnsetPreviewMode_whenGetPreviewMode_expectFalse() {
        textControl.setPreviewMode(false);
        assertFalse(textControl.isPreviewMode());
    }

}
