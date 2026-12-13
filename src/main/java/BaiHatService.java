import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBaiHat = new ArrayList<>();
    //ham them
    public boolean themBaiHat(BaiHat bh){
        //cac truong ko dc de trong
        if (bh == null){
            throw new IllegalArgumentException("Doi tg bai hat ko dc de trong");
        }
        //validate
        if (bh.getMa() == null || bh.getMa().trim().isEmpty() || bh.getTen() == null || bh.getTen().trim().isEmpty() ||
        bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty() || bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Cac trg ko dc de trong");
        }
        //thoi luong 2.50 den 7.00
        if (bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7.00f){
            throw new IllegalArgumentException("Thoi luong cua bai hat nam trg khoang 2.5 den 7 phut");
        }
        dsBaiHat.add(bh);
        return true;
    }
}
