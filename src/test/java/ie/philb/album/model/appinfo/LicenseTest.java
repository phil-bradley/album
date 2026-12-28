/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.model.appinfo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class LicenseTest {

    @Test
    void testGettersAndSetters() {
        License license = new License();

        assertNull(license.getName());
        assertNull(license.getUrl());
        assertNull(license.getFile());
        assertNull(license.getDistribution());

        license.setName("Apache License 2.0");
        license.setUrl("https://www.apache.org/licenses/LICENSE-2.0");
        license.setFile("apache-2.0.txt");
        license.setDistribution("repo");

        assertEquals("Apache License 2.0", license.getName());
        assertEquals("https://www.apache.org/licenses/LICENSE-2.0", license.getUrl());
        assertEquals("apache-2.0.txt", license.getFile());
        assertEquals("repo", license.getDistribution());
    }

    @Test
    void testEqualsAndHashCode() {
        License license1 = new License();
        license1.setName("MIT");
        license1.setUrl("https://opensource.org/licenses/MIT");

        License license2 = new License();
        license2.setName("MIT");
        license2.setUrl("https://opensource.org/licenses/MIT");

        License license3 = new License();
        license3.setName("GPL");
        license3.setUrl("https://www.gnu.org/licenses/gpl-3.0.html");

        assertEquals(license1, license2);
        assertEquals(license1.hashCode(), license2.hashCode());
        org.junit.jupiter.api.Assertions.assertNotEquals(license1, license3);
    }

    @Test
    void testToString() {
        License license = new License();
        license.setName("MIT");
        license.setUrl("https://opensource.org/licenses/MIT");

        String str = license.toString();
        org.junit.jupiter.api.Assertions.assertTrue(str.contains("MIT"));
        org.junit.jupiter.api.Assertions.assertTrue(str.contains("https://opensource.org/licenses/MIT"));
    }
}
