package PerulanganArray;

public class TugasArray2 {
    public static void main(String[] args) {
        String[] Matapeajaran = {"Bahasa Indonesia", "Matematika", "IPA", "IPS", "Bahasa Inggris","PJOK"};
       System.out.println("Daftar Mata Pelajaran:");
       
       for (int i = 0; i < Matapeajaran.length; i++) {
           System.out.println((i + 1) + ". " + Matapeajaran[i]);
       }
    }
}
