//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

//tên class phải trùng tên file
public class Main{
//    tên main không được sửa
//    vì đây là java sẽ chạy code
    public static void main(String[] args) {
//        làm quen in dữ liệu ra terminal
        System.out.println("hello world!!");
        System.out.println("tôi tên vi");
        System.out.println("tôi học khóa fullstack testing");
//         1. học khai báo biến
//        số (nguyên, thực, chuỗi, k tự)
//        <kiê dữ liệu> <tên biến>;
//        <kieeur dữ liệu> <tên biến> = <giá trị mặc định>;
        int soTestCase = 3;
        String ten = "Nguyễn Văn A";
        double thoiGian = 2.5;
        boolean isPassed = true;
        System.out.println("số test case " + soTestCase);
        System.out.println("tên " + ten);
        System.out.println("thời gian " + thoiGian);
        System.out.println(isPassed);

//        ép kiểu
//        số thức -> sô nguyên
        int a = (int) 10.5;
//        chuỗi -> số
        int timeout = Integer.parseInt("10");
//        số -> chuỗi
        String num = String.valueOf(10);
//        hằng số - là biến lưu trữ giá trị không đổi
//        BASE_URL, TIMEOUT, USERNAME, TOKEN,...
        final String BASE_URL = "https://demo1.cybersoft.edu.vn/";
//        In -> chuột - 150000 - true
        String tenSanPham = "chuột";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + " - " + giaTien + " - " + isThanhToan);

//        Nhập dữ liệu từ bàn phiím
//        => scanner
//        b1: tạo đối tượng scanner
        Scanner scanner = new Scanner(System.in);
//        Nhập dữ liệu từ bàn phím -> cần có label - thông báo cho user biết nhập gì
//        khi vừa nhập số vừa chữ thì ép về chữ (nextLine())
//        Nơi nào dùng dữ liệu khác thì convert về kiểu tương ứng
//        Integer.parseInt(scanner.nextLine());
//        Double.parseDouble(scanner.nextLine());
//        Boolean.parseBoolean(scanner.nextLine());
//        System.out.println("nhập số: ");
//        int num1 = scanner.nextInt();
//        int num1 = Integer.parseInt(scanner.nextLine());
//        System.out.println(num1);
//        System.out.println("Nhập tên: ");
//        String name = scanner.nextLine();
//        System.out.println(name);
//        System.out.println("Nhập số thực:");
//        double dou = Double.parseDouble(scanner.nextLine());
//        System.out.println(dou);

//        Toán tử: + - * /(chia lấy nguyên) %(chia lấy dư)
        int num3 = 10;
        int num4 = 3;
        int sum = num3 + num4;
        System.out.println("tổng num3 + num4 = " + sum);
//        c2: không cần báo biến sum
        System.out.println("tổng num3 + num4 = " + (num3 + num4));
        num3 += 1; //num3 = num3 +1
//        num3++; //num3 = num3 +1
//        ++num3; //num3 = num3 +1

        int num5 = 10;
        int num6 = num5++;
//        gán giá trị num5 =10 cho num6 =6, sau đó tăng num5 ++ =11
        System.out.println(num5);
        System.out.println(num6);

        int num7 = ++num5; //tăng num5++ sau đó mới gán cho num7

//        phép trừ tương tự
//        phép nhân chia không có // ** %%
//        Đúng: num7 *=3; num7 /=3; num7 %=2;

//        phép toán logic
//        LƯU Ý: các phép toán so sánh luôn đi kèm với condition statement
//        và toán tử 3 ngôi (bản rút gọn của if-else)
//        nối nhiều điều kiện (&& - and, || - or)
//        !(phủ định) làm gọn code
//        ex: if(expected == false) => if(!expected)
        int expected = 200;
        int actual = 404;
        boolean result1 = expected == actual; //false
        boolean result2 = expected != actual; //true
//        if-else statement
//        bài 1: kiểm tra tính chẵn lẻ của số nguyên
        int soNguyen = 10;
        kiemTraChanLe(soNguyen);

//        bài 2: xếp loại học sinh dựa vào điểm trung bình
//        9 <= diemTB <=10: Xuất sắc
//        8 <= diemTB <9: Gioi
//        6.5 <= diemTB < 8: Khá
//        5 <= diemTB < 6.5: TB
//        diemTB <5: yếu
        double diemTB = 4;
        xepLoaiHocLuc(diemTB);

//        bài 3: tìm số lớn nhất trong 3 só nguyên
        int so1 = 11;
        int so2 = 3;
        int so3 = 10;
        int maximun = soLonNhat(so1, so2, so3);
        System.out.println("Số lớn nhât là " + maximun);

//        VIẾT HÀM:
//        Hiện tại trong hàm main có quá nhiều code, muốn chạy 1 dòng phải cmt dòng khác
//        -> quá cồng kềnh, phải tách nhỏ code thành từng hàm
//        cú pháp:
//        <phạm vi truy cập: public, private, protected> <kiểu dữ liệu> <tên hàm>(chứa các tham số) {
//          logic code
//    }

    }
//    bài 1: viết hàm kiểm tra tính chẵ lẻ của một số nguyên
//    nguyên tắc mô hình 3 khối
//    input - output - process
//    input: số nguyên -> int soNguyen -> tham số của hàm
//    output: tùy yêu cầu
//    - in true/false -> boolean -> kiểu dữ liệu của hàm
//    - in thông báo -> void
//    process:
//    soNguyen % 2 == 0 -> số chẵn
//    soNguyen % 2 != 0 -> số lẻ
    public static void kiemTraChanLe(int soNguyen){
        if (soNguyen % 2 == 0){
            System.out.println(soNguyen + " " + "chẵn");
        }else {
            System.out.println(soNguyen + " " + "lẻ");
        }
    }

//    bài 2: tìm số lớn nhất trong 3 số
//    input: 3 số nguyên
//    output: max -> kiểu dữ liệu int
//    process: ...
    public static int soLonNhat (int so1, int so2, int so3){
        int maximum = so1;
        if(so2 > maximum){
            maximum = so2;
        }
        if (so3 > maximum){
            maximum = so3;
        }
        return maximum;
    }

//    bài 3: sếp loại học sinh bằng diemTB
//    input: double diemTB
//    output: void
    public static void xepLoaiHocLuc (double diemTB){
        if (9 <= diemTB && diemTB <= 10) {
            System.out.println(diemTB + " " + "xuất sắc");
        } else if (8 <= diemTB && diemTB < 9) {
            System.out.println(diemTB + " " + "gioi");
        } else if (6.5 <= diemTB && diemTB < 8) {
            System.out.println(diemTB + " " + "Khá");
        } else if (5 <= diemTB && diemTB < 6.5) {
            System.out.println(diemTB + " " + "Trung bình");
        } else {
            System.out.println(diemTB + " " + "Yếu");
        }
    }

//SWITCH CASE:
    String browser = "edge";
    switch (browser){
        case "chrome":
            System.out.println("Trình duyệt chrome");
            break;
        case "firefox":
            System.out.println("Trình duyệt firefox");
            break;
    }
}

