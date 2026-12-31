package dev.wildbonds.client;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FaceWindowTest {
    private final FaceWindow face=new FaceWindow();
    private void cover(float x,float u,float v,float radius){
        if(face.plane(0,x,u,v,radius) && face.plane(1,-.5f,0,1,1)
            && face.plane(2,.1f,0,0,1))face.trim();
    }

    @Test void twoBoxesHideTheSurfaceTogether(){
        face.reset();
        cover(0,1,0,.55f);
        assertEquals(.55f,face.left,1e-5);
        assertFalse(face.empty());
        cover(-1,1,0,.55f);
        assertTrue(face.empty());
    }
    @Test void leaveBothEndsWhenOnlyTheMiddleIsHidden(){
        face.reset();
        cover(-.5f,1,0,.19f);
        assertTrue(face.full());
    }
    @Test void angledCoverKeepsTheExposedCorner(){
        face.reset();
        cover(0,1,.25f,.5f);
        assertEquals(.25f,face.left,1e-5);
        assertEquals(1,face.right);
        assertEquals(0,face.top);
        assertEquals(1,face.bottom);
    }
    @Test void mirroredTextureKeepsTheOtherEdge(){
        face.reset();
        cover(1,-1,0,.31f);
        assertEquals(.69f,face.right,1e-5);
        assertEquals(0,face.left);
    }
    @Test void touchingFaceAndEmptySpaceDoNotHideAnything(){
        face.reset();
        cover(1,1,0,1);
        cover(-2,0,1,.5f);
        assertTrue(face.full());
    }
}
