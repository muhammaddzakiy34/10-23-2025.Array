public class soalArray2 {
    public static void main(String[] args) {
        String mataPelajaran[] = new String[6];
        mataPelajaran[0] = "Matematika";
        mataPelajaran[1] = "Bahasa Indonesia";  
        mataPelajaran[2] = "Bahasa Inggris";
        mataPelajaran[3] = "IPA";
        mataPelajaran[4] = "IPS";
        mataPelajaran[5] = "Seni Budaya";   
        for (int i = 0; i < mataPelajaran.length; i++) {
            System.out.println(mataPelajaran[i]);
        }
    }
}
