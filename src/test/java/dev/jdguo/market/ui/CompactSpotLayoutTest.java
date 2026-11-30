package dev.jdguo.market.ui;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class CompactSpotLayoutTest {
    @Test void guiScalesOneThroughFourHaveAnInBoundsSpotView() {
        for(int[] size:new int[][]{{1280,880},{640,440},{427,294},{320,220}}) {
            int w=size[0],h=size[1];
            assertTrue(MarketLayout.supportsSpot(w,h));
            var view=MarketLayout.spot(w,h);
            assertEquals(w<480||h<300,view.compact());
            for(var panel:new MarketLayout.Box[]{view.listings(),view.details(),view.order(),view.book()}) {
                assertTrue(panel.x()+panel.width()<=w);
                assertTrue(panel.y()+panel.height()<=h-22);
            }
            if(view.compact()) {
                assertTrue(view.listings().height()>=141);
                assertTrue(view.book().height()>=132);
                assertTrue(view.order().height()>=132);
                assertTrue(view.order().width()/2>=154);
            }
        }
    }
}
