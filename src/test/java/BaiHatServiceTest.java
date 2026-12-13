import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void SetUp(){
        service = new BaiHatService();
    }
    //thoi luong2.5, 3.5, 2.6, 7, 6.9
    //KHL: 2.4, 7.1
    @Test
    public void HL_bien2_50(){
        BaiHat bh = new BaiHat("BH001", "Hoa", "TrangNT", 2.50f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien2_60(){
        BaiHat bh = new BaiHat("BH001", "Hoa", "TrangNT", 2.60f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien6_90(){
        BaiHat bh = new BaiHat("BH001", "Hoa", "TrangNT", 6.90f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien7_00(){
        BaiHat bh = new BaiHat("BH001", "Hoa", "TrangNT", 7.00f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien2_40(){
        BaiHat bh = new BaiHat("BH001", "Hoa", "TrangNT", 2.40f, "pop");
        assertThrows(IllegalArgumentException.class, () -> service.themBaiHat(bh));
    }
    //validate trong
    @Test
    public void KHL_matrong(){
        BaiHat bh = new BaiHat("", "Hoa", "TrangNT", 2.50f, "pop");
        assertThrows(IllegalArgumentException.class, () -> service.themBaiHat(bh));
    }
    @Test
    public void KHL_matrong1(){
        BaiHat bh = new BaiHat("", "", "", 2.50f, "");
        assertThrows(IllegalArgumentException.class, () -> service.themBaiHat(bh));
    }
}