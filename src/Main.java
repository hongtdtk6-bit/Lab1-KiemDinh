
public class Main {

    public static int tinhTongSoChan(int n) {
        int tong = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                tong += i;
            }
        }

        return tong ;
    }

    public static void main(String[] args) {
        System.out.println(tinhTongSoChan(30));
    }
}