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
class LicenseSummaryTest {

    @Test
    void testDependenciesInitiallyEmpty() {
        LicenseSummary summary = new LicenseSummary();
        assertNotNull(summary.getDependencies());
        assertTrue(summary.getDependencies().isEmpty());
    }

    @Test
    void testSetDependencies() {
        LicenseSummary summary = new LicenseSummary();

        Dependency dep1 = new Dependency();
        dep1.setGroupId("g1");
        dep1.setArtifactId("a1");
        dep1.setVersion("1.0");

        Dependency dep2 = new Dependency();
        dep2.setGroupId("g2");
        dep2.setArtifactId("a2");
        dep2.setVersion("2.0");

        List<Dependency> deps = new ArrayList<>();
        deps.add(dep1);
        deps.add(dep2);

        summary.setDependencies(deps);

        assertEquals(2, summary.getDependencies().size());
        assertEquals("g1", summary.getDependencies().get(0).getGroupId());
        assertEquals("g2", summary.getDependencies().get(1).getGroupId());
    }

    @Test
    void testSetDependenciesReplacesExisting() {
        LicenseSummary summary = new LicenseSummary();

        Dependency dep1 = new Dependency();
        dep1.setGroupId("old");
        List<Dependency> initial = new ArrayList<>();
        initial.add(dep1);
        summary.setDependencies(initial);

        assertEquals(1, summary.getDependencies().size());

        Dependency dep2 = new Dependency();
        dep2.setGroupId("new");
        List<Dependency> replacement = new ArrayList<>();
        replacement.add(dep2);
        summary.setDependencies(replacement);

        assertEquals(1, summary.getDependencies().size());
        assertEquals("new", summary.getDependencies().get(0).getGroupId());
    }

    @Test
    void testGetDependenciesReturnsUnmodifiableList() {
        LicenseSummary summary = new LicenseSummary();
        Dependency dep = new Dependency();
        List<Dependency> deps = new ArrayList<>();
        deps.add(dep);
        summary.setDependencies(deps);

        assertThrows(UnsupportedOperationException.class, () -> {
            summary.getDependencies().add(new Dependency());
        });
    }

    @Test
    void testToString() {
        LicenseSummary summary = new LicenseSummary();
        Dependency dep = new Dependency();
        dep.setGroupId("test-group");
        List<Dependency> deps = new ArrayList<>();
        deps.add(dep);
        summary.setDependencies(deps);

        String str = summary.toString();
        assertTrue(str.contains("LicenseSummary"));
        assertTrue(str.contains("dependencies"));
    }
}
