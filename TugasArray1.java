package PerulanganArray;

public class TugasArray1 {
    public static void main(String[] args) {
     String[] NamaKota = {"Malang", "Bondowoso", "Jember", "Banyuwangi", "Lumajang", "Surabaya","Situbondo"};
      System.out.println("Daftar Nama Kota di Jawa Timur");
      System.out.println("=================================");

      for (int i = 0; i < NamaKota.length; i++) {
          System.out.println("Kota " + (i + 1) + ": " + NamaKota[i]);
      }
    System.out.println("--------------------");
    }
}
