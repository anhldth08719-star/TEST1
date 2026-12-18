package Bai2;

public class Xe {
    private String maxe;
    private String tenxe;
    private String hangxe;
    private int namsx;
    private float giaban;

    public Xe(String maxe, String tenxe, String hangxe, int namsx, float giaban) {
        this.maxe = maxe;
        this.tenxe = tenxe;
        this.hangxe = hangxe;
        this.namsx = namsx;
        this.giaban = giaban;
    }

    public Xe() {
    }

    public String getMaxe() {
        return maxe;
    }

    public void setMaxe(String maxe) {
        this.maxe = maxe;
    }

    public String getTenxe() {
        return tenxe;
    }

    public void setTenxe(String tenxe) {
        this.tenxe = tenxe;
    }

    public String getHangxe() {
        return hangxe;
    }

    public void setHangxe(String hangxe) {
        this.hangxe = hangxe;
    }

    public int getNamsx() {
        return namsx;
    }

    public void setNamsx(int namsx) {
        this.namsx = namsx;
    }

    public float getGiaban() {
        return giaban;
    }

    public void setGiaban(float giaban) {
        this.giaban = giaban;
    }
}
