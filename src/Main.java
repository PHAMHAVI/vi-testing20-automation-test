import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args) {
//vòng lặp
//    for(khuyên dung cho auto test), while, do...while
//    b1: điều kiện bắt đầu vòng lặp
//    b2: tìm kiếm điều kiện kết thúc vòng lặp
//    b3: điều kiện để tiến tới điều kiện dừng
//    for(<điều kiện bắt đầu vòng lặp>; <đều kiện dừng>; <bước nhày>){
//    code ở đây
//    }
//    bài 1: in số từ 1 -> 50
//    có biến (i) để chạy xuyên suốt vòng lặp
//    b1: điều kiện bắt đầu vòng lặp: i=1
//    b2: điều kiện dừng: i<=50
//    b3: bước nhảy: i = i+1 => i++
//    for(int i=1; i<=50; i++){}
//    =>tạo function cho bài 1
        inSo1Den50();

//    bài 2: tính tổng số từ 1 -> 50
//    b1: điều kiện bắt đầu vòng lặp: i=1
//    b2: điều kiện dừng: i<=50
//    b3: bước nhảy: i++
//    for(int i=1; i<=50; i++){}
//    biến sum để tính tổng
        tong1Den50();
//    bài 3: tổng số chẳn từ 1 đến 100
        tongSoChanTu1Den100();
//    bài 4: bảng cửu chương
        bangCuuChuong(1);


//MÃNG ARRAY
        int[] arr = {4, 8, 6, 5, 9, 11};
//    bài 1: in các số trong mãng
        System.out.println("in mảng : ");
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

//    bài 2: in số chẳn trong mãng
        System.out.println("in số chẵn trong mảng : ");
        for(int i = 0; i <arr.length; i++){
            if (arr[i] %2 == 0){
                System.out.println(arr[i] + " ");
            }
        }
//    bài 3: tìm số lớn nhất trong mảng
        int max = arr[0]; //gán cho max là số đầu tiên
        for(int i = 1; i < arr.length; i++){ //duyệt i từ số thứ 2 'i=1'
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("Max là: " + max);

//    bài 4: đảo ngược mảng
//    b1: i = arr.length - 1 -> index cuối cùng của mảng
//    b2: i >= 0;
//    b3: i--;
        System.out.println("Mảng ngược: ");
        for (int i = arr.length - 1; i >= 0; i--){
            System.out.println(arr[i] + " ");
        }

//    bài 5: sắp xếp array theo thứ tự tăng dần
//    dùng thư viện của java để hỗ trợ sort
//    => arrays có sẵn của java
//    => sort()
//    LƯU Ý: Hàm sort sẽ làm thay đổi vị trí của mảng
//    SUGGEST: sao chép ra mảng mới rồi sử dụng -> hàm copyOf
//    sao chép bao nhiêu phần tử của mảng cũ
        int[] arrCopy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(arrCopy);
//    in các phần tử của arrCopy => toString()
        System.out.println(Arrays.toString(arrCopy));

//    load dữ liệu từ file csv, excel và lưu vào java
//    hiểu cách lưu đối tượng vào java => object, json
//    đối tượng users: taiKhoan, matKhau, email, expected
//    {"admin", "123456", "success"},
//    {"user", "123467", "fail"}
//    LƯU THEO DẠNG MA TRẬN (MATRIX) => M (SỐ HÀNG) xN (SỐ CỘT)
//    String[][]
        String[][] duLieu = {
                {"admin", "123456", "success"},
                {"user", "123467", "fail"}
        };

//    dùng 2 vòng for lồng nhau
//    vòng for 1: số hàng
//    vòng for 2: số cột
        for(int hang = 0; hang < duLieu.length; hang++){
            for(int cot = 0; cot < duLieu[hang].length; cot++){
                System.out.println(duLieu[hang][cot]);
            }
        }
//      ánh xạ Automation test - selenium
//      TestNG
//      Load dữ liệu => Object[][] của testNG






    }

    public static void inSo1Den50(){
        System.out.println("In các số từ 1 đến 50:");
        for (int i = 1; i <=50; i++){
            System.out.println(i);
        }
    }

    public static void tong1Den50(){
        int sum = 0;
        for (int i = 1; i<=50; i++){
            sum = sum + i; //sum += i
        }
        System.out.println("tổng 1 đến 50: " + sum);
    }

    public static void tongSoChanTu1Den100(){
        int sum = 0;
        for(int i = 2; i <= 100; i +=2){
            sum +=i;
        }
        System.out.println("tổng số chẳn từ 1 đến 100: " + sum);
    }

    //    public static void bangCuuChuong(){
//        for(int i = 1; i <= 10; i++){
//            int kq = i * 3;
//            System.out.println(i + " * 3 = " + kq);
//        }
//    }
    public static void bangCuuChuong(int n){
        if (n<1 || n>9){
            System.out.println("Nhập số ừ 2 đến 9: ");
            return; //dừng ngay khi u nằm ngoài 2 đến 9
        }
        for(int i = 1; i <= 10; i++){
//            cách 1: nối chuỗi -> phức tạp
//            System.out.println(n + " * " + i + " = " + n + i);

//            cách 2: String format ()
//            %d số nguyên
//            %s: chuỗi
//            %f: số thực
//            %b: boolean
//            %n: xuống dòng
//            %c: char (kí tự)
//            flag thường gặp:
//            - : căn trái : String.format("%-5d|, 42) -> "42     |"
//            0 : đếm số 0: String.format("%05d", 7) -> "00007" (đệm 4 số 0)
            String format = String.format("%d + %d = %d", n, i, n*i);
            System.out.println(format);
        }
    }
}

