import java.util.Scanner;

public class Main {
//CẤP ĐỘ 1
    // Bài 1: Xóa nguyên âm
    static String xoaNguyenAm(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ("aeiouAEIOU".indexOf(c) == -1) {
                result += c;
            }
        }
        return result;
    }

    // Bài 2: Số lớn thứ hai (không tính số trùng với max)
    static int soLonThuHai(int[] a) {
        int max = Integer.MIN_VALUE;
        int soThuHai = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > max) {
                soThuHai = max;
                max = x;
            } else if (x > soThuHai && x < max) {
                soThuHai = x;
            }
        }
        return soThuHai;
    }

    // Bài 3: Tổng số chẵn từ 0 đến n
    static int tongChan(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }

    // Bài 4: Đếm số từ
    static int demTu(String s) {
        s = s.trim();
        if (s.isEmpty())
            return 0;
        return s.split("\\s+").length;
    }

    // Bài 5: Chữ cái đầu mỗi từ
    static String chuCaiDauMoiTu(String s) {
        s = s.trim();
        if (s.isEmpty()) return "";
        String kq = "";
        for (String word : s.split("\\s+")) {
            kq += word.charAt(0) + " ";
        }
        return kq.trim();
    }


//CẤP ĐỘ 2
// Bài 2: Kiểm tra chuỗi đối xứng
    static boolean laDoiXung(String chuoi) {
        int trai = 0;
        int phai = chuoi.length() - 1;
        while (trai < phai) {
            if (chuoi.charAt(trai) != chuoi.charAt(phai)) {
                return false;
            }
            trai++;
            phai--;
        }
        return true;
    }

    // Bài 3: Xóa ký tự lặp lại
    static String xoaKyTuLap(String chuoi) {
        String ketQua = "";
        for (int i = 0; i < chuoi.length(); i++) {
            char kyTu = chuoi.charAt(i);
            if (ketQua.indexOf(kyTu) == -1) {
                ketQua += kyTu;
            }
        }
        return ketQua;
    }

    public static void main(String[] args) {
        System.out.println("Cấp độ 1 - Bài 1: " + xoaNguyenAm("Cybersoft"));
        System.out.println("Cấp độ 1 - Bài 2: " + soLonThuHai(new int[]{1, 3, 6, 5, 0, 2}));
        System.out.println("Cấp độ 1 - Bài 3: " + tongChan(10));
        System.out.println("Cấp độ 1 - Bài 4: " + demTu("Hello World Hello World"));
        System.out.println("Cấp độ 1 - Bài 5: " + chuCaiDauMoiTu("Hello World Hello World"));
        System.out.println("Cấp độ 2 - Bài 7: " + laDoiXung("madam"));
        System.out.println("Cấp độ 3 - Bài 8: " + xoaKyTuLap("programming"));
    }
}