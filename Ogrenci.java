import java.io.Serializable;

public class Ogrenci implements Serializable {
    private String isim;
    private int yas;
    private transient String sifre;

    public Ogrenci(String isim, int yas, String sifre) {
        this.isim = isim;
        this.yas = yas;
        this.sifre = sifre;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    @Override
    public String toString() {
        return "Ogrenci{" +
                "isim='" + isim + '\'' +
                ", yas=" + yas +
                ", sifre='" + sifre + '\'' +
                '}';
    }
}
