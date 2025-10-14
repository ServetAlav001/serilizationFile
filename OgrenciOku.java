import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class OgrenciOku {
    public static void main(String[] args)
    {
        try (FileInputStream dosya = new FileInputStream("ogrenciler.bin");
             ObjectInputStream okuyucu = new ObjectInputStream(dosya)){

            ArrayList<Ogrenci> ogrenciler = (ArrayList<Ogrenci>) okuyucu.readObject();
            System.out.println("ogrenciler basarili bir sekilde okundu...");

            for (Ogrenci o: ogrenciler)
            {
                System.out.println(o);
            }
        } catch (FileNotFoundException e) {
            System.out.println("dosya bulunamadi...");
        } catch (IOException e) {
            System.out.println("dosyada bilinmeyen bir hata olustu...");
        } catch (ClassNotFoundException e) {
            System.out.println("dosya klasi bulunamadi");
        }
    }
}
