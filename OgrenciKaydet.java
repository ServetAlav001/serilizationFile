import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class OgrenciKaydet {
    public static void main(String[] args)
    {
        ArrayList<Ogrenci> Ogrenciler = new ArrayList<Ogrenci>();
        Ogrenciler.add(new Ogrenci("servet",25,"12345"));
        Ogrenciler.add(new Ogrenci("ahmet",20,"147852"));
        Ogrenciler.add(new Ogrenci("yavuz",41,"258963"));
        Ogrenciler.add(new Ogrenci("ferhat",26,"123963"));

        try (FileOutputStream dosya = new FileOutputStream("ogrenciler.bin");
                ObjectOutputStream yazici = new ObjectOutputStream(dosya)) {
            yazici.writeObject(Ogrenciler);
            System.out.println("ogrenciler basarili bir sekilde serilestirildi ve kaydedildi...");

        } catch (FileNotFoundException e) {
            System.out.println("dosya bulunamadi...");
        } catch (IOException e) {
            System.out.println("dosyada bilinmeyen bir hata olustu...");
        }
    }
}
