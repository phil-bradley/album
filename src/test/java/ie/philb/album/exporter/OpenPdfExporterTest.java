/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.exporter;

import ie.philb.album.model.AlbumModel;
import ie.philb.album.model.PageGeometry;
import ie.philb.album.model.PageEntryType;
import ie.philb.album.model.PageSize;
import ie.philb.album.util.TestUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 *
 * @author philb
 */
class OpenPdfExporterTest {

    @TempDir
    File tempDir;

    @Test
    void testExportAlbumWithImagePage() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        album.addPage(0, PageGeometry.rectangle(2, 2));

        // Set an image on the first entry
        File imageFile = TestUtils.getTestImageFile();
        album.getPages().get(0).setImage(imageFile, 0);

        File outputFile = new File(tempDir, "test-image.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();
        assertDoesNotThrow(() -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });

        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    void testExportAlbumWithTextPage() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        album.addPage(0, PageGeometry.rectangle(PageEntryType.Text, 1, 1));

        // Set text on the entry
        album.getPages().get(0).getPageEntries().get(0).getTextControlModel().setText("Hello, PDF World!");

        File outputFile = new File(tempDir, "test-text.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();
        assertDoesNotThrow(() -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });

        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    void testExportAlbumWithMultiplePages() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Landscape, 10, 10);
        album.addPage(0, PageGeometry.rectangle(1, 1));
        album.addPage(1, PageGeometry.rectangle(2, 2));
        album.addPage(2, PageGeometry.rectangle(PageEntryType.Text, 1, 1));

        File imageFile = TestUtils.getTestImageFile();
        album.getPages().get(0).setImage(imageFile, 0);
        album.getPages().get(1).setImage(imageFile, 0);
        album.getPages().get(1).setImage(imageFile, 1);
        album.getPages().get(2).getPageEntries().get(0).getTextControlModel().setText("Page 3 text");

        File outputFile = new File(tempDir, "test-multi.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();
        assertDoesNotThrow(() -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });

        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    void testExportAlbumWithEmptyPage() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        album.addPage(0, PageGeometry.rectangle(2, 2));
        // No image set — entry has no image

        File outputFile = new File(tempDir, "test-empty.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();
        assertDoesNotThrow(() -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });

        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    void testExportAlbumWithUnderlinedText() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        album.addPage(0, PageGeometry.rectangle(PageEntryType.Text, 1, 1));

        var tcm = album.getPages().get(0).getPageEntries().get(0).getTextControlModel();
        tcm.setText("Underlined text");
        tcm.setUnderline(true);
        tcm.setBold(true);
        tcm.setItalic(true);

        File outputFile = new File(tempDir, "test-underline.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();
        assertDoesNotThrow(() -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });

        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    void testExportAlbumWithMultilineText() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        album.addPage(0, PageGeometry.rectangle(PageEntryType.Text, 1, 1));

        album.getPages().get(0).getPageEntries().get(0).getTextControlModel()
                .setText("Line 1\nLine 2\nLine 3");

        File outputFile = new File(tempDir, "test-multiline.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();
        assertDoesNotThrow(() -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });

        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    void testExportEmptyAlbumThrowsExportException() throws Exception {
        AlbumModel album = new AlbumModel(PageSize.A4_Portrait, 10, 10);
        // No pages added — PDF document will have no pages

        File outputFile = new File(tempDir, "test-empty-album.pdf");

        OpenPdfExporter exporter = new OpenPdfExporter();

        org.junit.jupiter.api.Assertions.assertThrows(ExportException.class, () -> {
            try (FileOutputStream os = new FileOutputStream(outputFile)) {
                exporter.export(album, os);
            }
        });
    }

    @Test
    void testExportExceptionClass() {
        ExportException ex = new ExportException("Test error", new RuntimeException("cause"));
        assertTrue(ex.getMessage().contains("Test error"));
        assertTrue(ex.getCause() instanceof RuntimeException);
    }
}
