import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SoGioTest {
    private SoGio soGio;
    @BeforeEach
    void setUp(){
        soGio = new SoGio();
    }
    @Test
    public void HL_bien7(){
        String thucTe = soGio.tinhPhiGuiXe(8);
        String mongMuon = "10000";
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_bien1(){
        String thucTe = soGio.tinhPhiGuiXe(2);
        String mongMuon = "5000";
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_bien23(){
        String thucTe = soGio.tinhPhiGuiXe(24);
        String mongMuon = "20000";
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void KHL_bienam1(){
       assertThrows(IllegalArgumentException.class, ()-> {soGio.tinhPhiGuiXe(-1);});
    }
    @Test
    public void KHL_bien25(){
       assertThrows(IllegalArgumentException.class, ()-> {soGio.tinhPhiGuiXe(25);});
    }
}