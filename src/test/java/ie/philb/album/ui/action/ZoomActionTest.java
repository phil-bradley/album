/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ie.philb.album.ui.action;

import ie.philb.album.AppEventBus;
import ie.philb.album.AppSession;
import ie.philb.album.Context;
import ie.philb.album.model.AlbumModel;
import ie.philb.album.model.PageEntryModel;
import static ie.philb.album.model.PageEntryModel.ZOOM_SCALING_FACTOR;
import ie.philb.album.model.PageGeometry;
import ie.philb.album.model.PageModel;
import ie.philb.album.model.PageSize;
import ie.philb.album.util.TestUtils;
import ie.philb.album.view.PageEntryView;
import ie.philb.album.view.PageView;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 *
 * @author philb
 */
public class ZoomActionTest {

    @Test
    public void givenPageEntry_whenZoomedIn_expectedZoomFactorUpdated() throws Exception {

        AlbumModel albumModel = new AlbumModel(PageSize.A4_Landscape, 0, 0);
        Context context = new Context(null, new AppSession(new AppEventBus()));
        context.session().setAlbumModel(albumModel);

        AddPageAction action = new AddPageAction(context.session());
        action.doAction();

        PageModel pageModel = context.session().getAlbumModel().getPages().get(0);
        new SetGeometryAction(context.session(), pageModel, PageGeometry.square(2)).doAction();

        PageEntryModel pageEntryModel = pageModel.getPageEntries().get(0);

        PageView pageView = new PageView(context, context.session().getAlbumModel().getPages().get(0));
        PageEntryView pageEntryView = pageView.getPageEntryViews().get(0);

        assertEquals(1, pageEntryModel.getZoomFactor());

        new ZoomInAction(context.session(), pageEntryView).doAction();

        assertEquals(ZOOM_SCALING_FACTOR, pageEntryModel.getZoomFactor());

        new ZoomInAction(context.session(), pageEntryView).doAction();
        assertEquals(ZOOM_SCALING_FACTOR * ZOOM_SCALING_FACTOR, pageEntryModel.getZoomFactor());
    }

    @Test
    public void givenPageEntry_whenZoomedOut_expectedZoomFactorUpdated() throws Exception {

        AlbumModel albumModel = new AlbumModel(PageSize.A4_Landscape, 0, 0);
        Context context = new Context(null, new AppSession(new AppEventBus()));
        context.session().setAlbumModel(albumModel);

        AddPageAction action = new AddPageAction(context.session());
        action.doAction();

        PageModel pageModel = context.session().getAlbumModel().getPages().get(0);
        new SetGeometryAction(context.session(), pageModel, PageGeometry.square(2)).doAction();

        PageEntryModel pageEntryModel = pageModel.getPageEntries().get(0);

        PageView pageView = new PageView(context, context.session().getAlbumModel().getPages().get(0));
        PageEntryView pageEntryView = pageView.getPageEntryViews().get(0);

        assertEquals(1, pageEntryModel.getZoomFactor());

        new ZoomOutAction(context.session(), pageEntryView).doAction();

        assertEquals(1 / ZOOM_SCALING_FACTOR, pageEntryModel.getZoomFactor());

        new ZoomOutAction(context.session(), pageEntryView).doAction();
        assertEquals(1 / (ZOOM_SCALING_FACTOR * ZOOM_SCALING_FACTOR), pageEntryModel.getZoomFactor());
    }

    @Test
    public void givenPageEntry_whenZoomReset_expectedZoomFactorUpdated() throws Exception {

        AlbumModel albumModel = new AlbumModel(PageSize.A4_Landscape, 0, 0);
        Context context = new Context(null, new AppSession(new AppEventBus()));
        context.session().setAlbumModel(albumModel);

        AddPageAction action = new AddPageAction(context.session());
        action.doAction();

        PageModel pageModel = context.session().getAlbumModel().getPages().get(0);
        new SetGeometryAction(context.session(), pageModel, PageGeometry.square(2)).doAction();

        PageEntryModel pageEntryModel = pageModel.getPageEntries().get(0);

        PageView pageView = new PageView(context, context.session().getAlbumModel().getPages().get(0));
        PageEntryView pageEntryView = pageView.getPageEntryViews().get(0);

        assertEquals(1, pageEntryModel.getZoomFactor());

        new ZoomInAction(context.session(), pageEntryView).doAction();
        new ZoomInAction(context.session(), pageEntryView).doAction();

        assertEquals(ZOOM_SCALING_FACTOR * ZOOM_SCALING_FACTOR, pageEntryModel.getZoomFactor());

        new ZoomResetAction(context.session(), pageEntryView).doAction();
        assertEquals(1, pageEntryModel.getZoomFactor());
    }

    @Test
    public void givenPageEntry_whenZoomToCoverFit_expectedZoomFactorUpdated() throws Exception {

        AlbumModel albumModel = new AlbumModel(PageSize.A4_Landscape, 0, 0);
        Context context = new Context(null, new AppSession(new AppEventBus()));
        context.session().setAlbumModel(albumModel);

        AddPageAction action = new AddPageAction(context.session());
        action.doAction();

        PageModel pageModel = context.session().getAlbumModel().getPages().get(0);
        new SetGeometryAction(context.session(), pageModel, PageGeometry.square(2)).doAction();

        PageEntryModel pageEntryModel = pageModel.getPageEntries().get(0);
        pageEntryModel.setImageFile(TestUtils.getTestImageFile()); // 275 x 183

        PageView pageView = new PageView(context, context.session().getAlbumModel().getPages().get(0));
        PageEntryView pageEntryView = pageView.getPageEntryViews().get(0);
        pageEntryView.setSize(100, 100);

        // A zoom factor of 1 means that the image firs within the view leaving blank space
        // either vertically or horizontally
        // The cover fit zoom occupies all avaialble space, clipping if necessary
        // Therefore, this zoom factor = width/height 
        double expectedZoom = (double)275 / (double)183;
        new ZoomToCoverFitAction(context.session(), pageEntryView).doAction();

        assertEquals(expectedZoom, pageEntryModel.getZoomFactor());

        new ZoomResetAction(context.session(), pageEntryView).doAction();
        assertEquals(1, pageEntryModel.getZoomFactor());
    }

}
