import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XepLoaiHocLucTest {
    private XepLoaiHocLuc hocLuc;
    @BeforeEach
    void setUp(){
        hocLuc = new XepLoaiHocLuc();
    }
    @Test
    public void bien0(){
        assertEquals("Yeu", hocLuc.xepLoai(0.0));
    }
    @Test
    public void bien4(){
        assertEquals("Trung binh", hocLuc.xepLoai(4.0));
    }
    @Test
    public void bien10(){
        assertEquals("Xuat sac", hocLuc.xepLoai(10.0));
    }
    @Test
    public void bien11ngoaile(){
        assertThrows(IllegalArgumentException.class, () -> hocLuc.xepLoai(11));
    }
}