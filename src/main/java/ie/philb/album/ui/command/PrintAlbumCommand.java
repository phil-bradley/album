/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ie.philb.album.ui.command;

import ie.philb.album.Context;
import ie.philb.album.exporter.AlbumExporter;
import ie.philb.album.ui.action.CreatePdfAction;
import ie.philb.album.ui.action.PrintPdfAction;
import ie.philb.album.ui.action.callback.Callback;
import ie.philb.album.ui.common.Dialogs;
import ie.philb.album.ui.resources.Icons;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.IOException;
import javax.print.PrintService;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;
import org.apache.pdfbox.pdmodel.PDDocument;

/**
 *
 * @author philb
 */
public class PrintAlbumCommand extends AbstractCommand {

    private boolean exportComplete;
    private File pdfExportFile = null;
    private PDDocument document = null;

    private final AlbumExporter albumExporter;

    public PrintAlbumCommand(Context context, AlbumExporter exporter) {
        this(context, exporter, null);
    }

    public PrintAlbumCommand(Context context, AlbumExporter exporter, PDDocument document) {
        super(context);
        this.albumExporter = exporter;
        this.document = document;
    }

    private void exportAlbum() {

        PrintProgressDialog dialog = new PrintProgressDialog(context.ui());
        dialog.setLocationRelativeTo(context.ui());

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {

                try {
                    pdfExportFile = File.createTempFile("album-", ".pdf");

                    if (document != null) {
                        document.save(pdfExportFile);
                        exportComplete = true;
                    } else {
                        new CreatePdfAction(context.session(), albumExporter, pdfExportFile).execute(new Callback<Void>() {
                            @Override
                            public void onSuccess(Void result) {
                                exportComplete = true;
                            }

                            @Override
                            public void onFailure(Exception ex) {
                                Dialogs.showErrorMessage(context.ui(), "Failed to create PDF", ex);
                            }
                        });

                    }

                } catch (IOException ex) {
                    Dialogs.showErrorMessage(context.ui(), "Cannot create PDF export", ex);
                }

                return null;
            }

            @Override
            protected void done() {
                dialog.dispose();
            }
        }.execute();

        dialog.setVisible(true);
    }

    @Override
    public void execute() {

        exportAlbum();

        if (exportComplete) {

            PrinterJob job = PrinterJob.getPrinterJob();
            PrintService printService;

            if (job.printDialog()) {
                printService = job.getPrintService();

                if (printService == null) {
                    Dialogs.showInfoMessage(context.ui(), "Printer not found");
                    return;
                }

                doPrint(pdfExportFile, job);
            } else {
                Dialogs.showInfoMessage(context.ui(), "Print cancelled");
            }

        }

    }

    private void doPrint(File pdf, PrinterJob job) {

        new PrintPdfAction(context.session(), pdf, job).execute(new Callback<Void>() {
            @Override
            public void onSuccess(Void result) {
            }

            @Override
            public void onFailure(Exception ex) {
                Dialogs.showErrorMessage(context.ui(), "Failed to print", ex);
            }
        });
    }

    private class PrintProgressDialog extends JDialog {

        public PrintProgressDialog(Frame parent) {
            super(parent, "Generating PDF for print", true);
            setUndecorated(true);

            JPanel content = new JPanel(new BorderLayout());
            content.setBorder(BorderFactory.createRaisedBevelBorder());

            JLabel exportLabel = new JLabel("", SwingConstants.CENTER);
            exportLabel.setText("Creating PDF, Please wait...");
            exportLabel.setIcon(Icons.Regular.EXPORT);

            content.add(exportLabel, BorderLayout.CENTER);
            setContentPane(content);

            setSize(300, 150);
            setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        }
    }
}
