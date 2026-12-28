/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.model.appinfo;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class DependencyTest {

    @Test
    void testGettersAndSetters() {
        Dependency dep = new Dependency();
        dep.setGroupId("com.fasterxml.jackson.core");
        dep.setArtifactId("jackson-databind");
        dep.setVersion("2.19.2");

        assertEquals("com.fasterxml.jackson.core", dep.getGroupId());
        assertEquals("jackson-databind", dep.getArtifactId());
        assertEquals("2.19.2", dep.getVersion());
    }

    @Test
    void testLicensesInitiallyEmpty() {
        Dependency dep = new Dependency();
        assertNotNull(dep.getLicenses());
        assertTrue(dep.getLicenses().isEmpty());
    }

    @Test
    void testSetLicenses() {
        Dependency dep = new Dependency();

        License license1 = new License();
        license1.setName("Apache 2.0");
        License license2 = new License();
        license2.setName("MIT");

        List<License> licenses = new ArrayList<>();
        licenses.add(license1);
        licenses.add(license2);

        dep.setLicenses(licenses);

        assertEquals(2, dep.getLicenses().size());
        assertEquals("Apache 2.0", dep.getLicenses().get(0).getName());
        assertEquals("MIT", dep.getLicenses().get(1).getName());
    }

    @Test
    void testSetLicensesReplacesExisting() {
        Dependency dep = new Dependency();

        License license1 = new License();
        license1.setName("Old License");
        dep.getLicenses(); // initialize
        List<License> initial = new ArrayList<>();
        initial.add(license1);
        dep.setLicenses(initial);

        assertEquals(1, dep.getLicenses().size());

        License license2 = new License();
        license2.setName("New License");
        List<License> replacement = new ArrayList<>();
        replacement.add(license2);
        dep.setLicenses(replacement);

        assertEquals(1, dep.getLicenses().size());
        assertEquals("New License", dep.getLicenses().get(0).getName());
    }

    @Test
    void testGetLicensesReturnsUnmodifiableList() {
        Dependency dep = new Dependency();
        License license = new License();
        license.setName("Test");
        List<License> licenses = new ArrayList<>();
        licenses.add(license);
        dep.setLicenses(licenses);

        assertThrows(UnsupportedOperationException.class, () -> {
            dep.getLicenses().add(new License());
        });
    }

    @Test
    void testEqualsAndHashCode() {
        Dependency dep1 = new Dependency();
        dep1.setGroupId("g1");
        dep1.setArtifactId("a1");
        dep1.setVersion("1.0");

        Dependency dep2 = new Dependency();
        dep2.setGroupId("g1");
        dep2.setArtifactId("a1");
        dep2.setVersion("1.0");

        Dependency dep3 = new Dependency();
        dep3.setGroupId("g2");
        dep3.setArtifactId("a2");
        dep3.setVersion("2.0");

        assertEquals(dep1, dep2);
        assertEquals(dep1.hashCode(), dep2.hashCode());
        org.junit.jupiter.api.Assertions.assertNotEquals(dep1, dep3);
    }
}
