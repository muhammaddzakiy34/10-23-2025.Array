public class soalArray3 {
    public static void main(String[] args) {
        //Menyimpan 5 nama hewan peliharaan 
        String[] hewan = {"Kucing", "Anjing", "Ikan", "Burung", "Kelinci", "Hamster", "Kura-kura", "Kuda", "Sapi", "Kambing"};
        System.out.println("nama hewan yang memiliki nama lebih dari 4 karakter:");

        //menampilkan semua nama hewan yang memiliki nama lebih dari 4 karakter
        for (int i = 0; i < hewan.length; i++) {
            if (hewan[i].length() > 4) {
                System.out.println(hewan[i]);
            }
        }
    }
}
