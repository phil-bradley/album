/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.model.appinfo;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
class LicenseInfoHtmlRendererTest {

    @Test
    void testGetHtmlWithEmptySummary() {
        LicenseSummary summary = new LicenseSummary();
        LicenseInfoHtmlRenderer renderer = new LicenseInfoHtmlRenderer(summary);

        String html = renderer.getHtml();

        assertTrue(html.contains("<html>"));
        assertTrue(html.contains("Acknowledgements"));
        assertTrue(html.contains("</html>"));
        assertTrue(!html.contains("__BODY__"));
    }

    @Test
    void testGetHtmlWithSingleDependencyAndLicense() {
        LicenseSummary summary = new LicenseSummary();

        License license = new License();
        license.setName("Apache License 2.0");
        license.setUrl("https://www.apache.org/licenses/LICENSE-2.0");

        Dependency dep = new Dependency();
        dep.setGroupId("com.example");
        dep.setArtifactId("mylib");
        dep.setVersion("1.0.0");

        List<License> licenses = new ArrayList<>();
        licenses.add(license);
        dep.setLicenses(licenses);

        List<Dependency> deps = new ArrayList<>();
        deps.add(dep);
        summary.setDependencies(deps);

        LicenseInfoHtmlRenderer renderer = new LicenseInfoHtmlRenderer(summary);
        String html = renderer.getHtml();

        assertTrue(html.contains("<b>com.example.mylib v1.0.0</b>"));
        assertTrue(html.contains("<a href='https://www.apache.org/licenses/LICENSE-2.0'>Apache License 2.0</a>"));
        assertTrue(!html.contains("__BODY__"));
    }

    @Test
    void testGetHtmlWithMultipleDependencies() {
        LicenseSummary summary = new LicenseSummary();

        Dependency dep1 = new Dependency();
        dep1.setGroupId("org.first");
        dep1.setArtifactId("lib1");
        dep1.setVersion("1.0");

        License lic1 = new License();
        lic1.setName("MIT");
        lic1.setUrl("https://opensource.org/licenses/MIT");
        List<License> licenses1 = new ArrayList<>();
        licenses1.add(lic1);
        dep1.setLicenses(licenses1);

        Dependency dep2 = new Dependency();
        dep2.setGroupId("org.second");
        dep2.setArtifactId("lib2");
        dep2.setVersion("2.0");

        License lic2 = new License();
        lic2.setName("GPL-3.0");
        lic2.setUrl("https://www.gnu.org/licenses/gpl-3.0.html");
        List<License> licenses2 = new ArrayList<>();
        licenses2.add(lic2);
        dep2.setLicenses(licenses2);

        List<Dependency> deps = new ArrayList<>();
        deps.add(dep1);
        deps.add(dep2);
        summary.setDependencies(deps);

        LicenseInfoHtmlRenderer renderer = new LicenseInfoHtmlRenderer(summary);
        String html = renderer.getHtml();

        assertTrue(html.contains("<b>org.first.lib1 v1.0</b>"));
        assertTrue(html.contains("<b>org.second.lib2 v2.0</b>"));
        assertTrue(html.contains("<a href='https://opensource.org/licenses/MIT'>MIT</a>"));
        assertTrue(html.contains("<a href='https://www.gnu.org/licenses/gpl-3.0.html'>GPL-3.0</a>"));
    }

    @Test
    void testGetHtmlWithDependencyWithMultipleLicenses() {
        LicenseSummary summary = new LicenseSummary();

        Dependency dep = new Dependency();
        dep.setGroupId("org.multi");
        dep.setArtifactId("duallib");
        dep.setVersion("3.0");

        License lic1 = new License();
        lic1.setName("CDDL-1.0");
        lic1.setUrl("https://opensource.org/licenses/CDDL-1.0");

        License lic2 = new License();
        lic2.setName("GPL-2.0");
        lic2.setUrl("https://www.gnu.org/licenses/old-licenses/gpl-2.0.html");

        List<License> licenses = new ArrayList<>();
        licenses.add(lic1);
        licenses.add(lic2);
        dep.setLicenses(licenses);

        List<Dependency> deps = new ArrayList<>();
        deps.add(dep);
        summary.setDependencies(deps);

        LicenseInfoHtmlRenderer renderer = new LicenseInfoHtmlRenderer(summary);
        String html = renderer.getHtml();

        assertTrue(html.contains("<b>org.multi.duallib v3.0</b>"));
        assertTrue(html.contains("<a href='https://opensource.org/licenses/CDDL-1.0'>CDDL-1.0</a>"));
        assertTrue(html.contains("<a href='https://www.gnu.org/licenses/old-licenses/gpl-2.0.html'>GPL-2.0</a>"));
    }

    @Test
    void testGetHtmlStructure() {
        LicenseSummary summary = new LicenseSummary();
        LicenseInfoHtmlRenderer renderer = new LicenseInfoHtmlRenderer(summary);

        String html = renderer.getHtml();

        // Verify the HTML template structure
        assertTrue(html.startsWith("<html>") || html.contains("<html>"));
        assertTrue(html.contains("<body background=\"#ffffff\">"));
        assertTrue(html.contains("<h1>Acknowledgements</h1>"));
        assertTrue(html.contains("</body>"));
        assertTrue(html.contains("</html>"));
    }
}
