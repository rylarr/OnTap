import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dsSanPham = new ArrayList<>();
    public boolean themSanPham(SanPham sp){
        // kiem tra doi tuong null
        if (sp == null){
            throw new IllegalArgumentException("Doi tg sp ko dc null");
        }
        if (sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("Ma sp ko dc de trong");
        }
        //ktra so luong: 1 den 200
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 200){
            throw new IllegalArgumentException("So luong nam trong khoang 1 den 200");
        }
        //validate ma ton tai
        for (SanPham item : dsSanPham){
            if (item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("Ma da ton tai" + sp.getMa());
            }
        }
        dsSanPham.add(sp);
        return true;
    }
}
