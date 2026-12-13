import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    public TinhTongSoLe tinhTongSoLe;
    @BeforeEach
    void SetUp(){
        tinhTongSoLe = new TinhTongSoLe();
    }
    //HL: 1 , 2 ,499 ,500
    //KHL: 0 , 501
    @Test
    public void HL_bien1(){
        int thucTe = tinhTongSoLe.tinhTong(1,500);
        int mongMuon = 62500;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_bien2(){
        int thucTe = tinhTongSoLe.tinhTong(2,500);
        int mongMuon = 62499;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_bien499(){
        int thucTe = tinhTongSoLe.tinhTong(499,500);
        int mongMuon = 499;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_bien500(){
        int thucTe = tinhTongSoLe.tinhTong(500,500);
        int mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }
    @Test
    public void HL_bien0(){
        assertThrows(IllegalArgumentException.class, () -> tinhTongSoLe.tinhTong(0,0));
    }
}