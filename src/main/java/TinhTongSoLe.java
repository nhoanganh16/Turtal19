public class TinhTongSoLe {
    public int TinhTong(int a, int b){
        if(a < 1 || b > 500 || a > b){
            throw new IllegalArgumentException("Chi nhan cac so le tu 1 -> 500");
        }
        int tong = 0;
        for(int i = a; i <= b; i++){
            if(i % 2 != 0){
                tong += i;
            }
        }
        return tong;
    }
}
