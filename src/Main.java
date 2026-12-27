// Cấp độ 1: Chuỗi và mảng cơ bản
public class Main {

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

    public static void main(String[] args) {
        System.out.println("Bài 1: " + xoaNguyenAm("Cybersoft"));
        System.out.println("Bài 2: " + soLonThuHai(new int[]{1, 3, 6, 5, 0, 2}));
        System.out.println("Bài 3: " + tongChan(10));
        System.out.println("Bài 4: " + demTu("Hello World Hello World"));
        System.out.println("Bài 5: " + chuCaiDauMoiTu("Hello World Hello World"));
    }
}