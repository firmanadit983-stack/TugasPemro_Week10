import java.util.Scanner;

public class CariAngkaArray {
     public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] a = {29, 31, 33, 35, 46};
        System.out.print("Mencari: ");
        int t = in.nextInt(), pos = -1;
        for (int i = 0; i < a.length && pos == -1; i++) { if (a[i] == t) { pos = i; } }
        System.out.println(pos == -1 ? t + " Tidak ditemukan" : t + " ada di indeks " + pos);
}
}