public class TerbesarDanTerkecil {
    public static void main(String[] args) {
        int[] nilai = {100, 20, 55, 62, 88};
        int maks = nilai[0], min = nilai[0]; 
        int iMaks = 0, iMin = 0;
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > maks) { 
                maks = nilai[i]; iMaks = i; 
            }
            if (nilai[i] < min) { 
                min = nilai[i]; iMin = i; 
            }
            System.out.println("Maks " + maks + " di indeks " + iMaks);
            System.out.println("Min  " + min + " di indeks " + iMin);
        }
    }

}