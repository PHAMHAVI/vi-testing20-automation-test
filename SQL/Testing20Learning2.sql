--bài tập quản lí nhà hàng 
CREATE TABLE users(
	user_id int primary key, 
	full_name varchar(100) not null, 
	email varchar(100) not null unique, 
	phone varchar(20), 
	age int, 
	city varchar(25), 
	created_at date 
)
--use AI to create data
INSERT INTO users (user_id, full_name, email, phone, age, city, created_at) VALUES
(1, 'Nguyễn Minh Anh', 'minh.anh.nguyen1@example.com', '0905123001', 24, 'Da Nang', '2025-01-10'),
(2, 'Trần Hoàng Nam', 'hoang.nam.tran2@example.com', '0905123002', 29, 'Ho Chi Minh', '2025-01-12'),
(3, 'Lê Thu Thảo', 'thu.thao.le3@example.com', '0905123003', 22, 'Ha Noi', '2025-01-15'),
(4, 'Phạm Quốc Bảo', 'quoc.bao.pham4@example.com', '0905123004', 31, 'Da Nang', '2025-01-18'),
(5, 'Hoàng Thị Mai', 'thi.mai.hoang5@example.com', '0905123005', 27, 'Hue', '2025-01-20'),
(6, 'Vũ Đức Minh', 'duc.minh.vu6@example.com', '0905123006', 35, 'Ha Noi', '2025-01-22'),
(7, 'Đặng Ngọc Linh', 'ngoc.linh.dang7@example.com', '0905123007', 21, 'Ho Chi Minh', '2025-01-25'),
(8, 'Bùi Tuấn Kiệt', 'tuan.kiet.bui8@example.com', '0905123008', 28, 'Da Nang', '2025-01-28'),
(9, 'Đỗ Phương Anh', 'phuong.anh.do9@example.com', '0905123009', 25, 'Can Tho', '2025-02-01'),
(10, 'Hồ Thanh Tùng', 'thanh.tung.ho10@example.com', '0905123010', 33, 'Ha Noi', '2025-02-04'),
(11, 'Ngô Khánh Huyền', 'khanh.huyen.ngo11@example.com', '0905123011', 26, 'Da Nang', '2025-02-07'),
(12, 'Dương Văn Hùng', 'van.hung.duong12@example.com', '0905123012', 40, 'Hai Phong', '2025-02-10'),
(13, 'Lý Mỹ Duyên', 'my.duyen.ly13@example.com', '0905123013', 23, 'Ho Chi Minh', '2025-02-12'),
(14, 'Phan Gia Huy', 'gia.huy.phan14@example.com', '0905123014', 30, 'Da Nang', '2025-02-15'),
(15, 'Trịnh Hải Yến', 'hai.yen.trinh15@example.com', '0905123015', 27, 'Nha Trang', '2025-02-18'),
(16, 'Đinh Quang Vinh', 'quang.vinh.dinh16@example.com', '0905123016', 32, 'Ha Noi', '2025-02-20'),
(17, 'Tạ Thùy Trang', 'thuy.trang.ta17@example.com', '0905123017', 24, 'Hue', '2025-02-23'),
(18, 'Lâm Minh Khôi', 'minh.khoi.lam18@example.com', '0905123018', 29, 'Ho Chi Minh', '2025-02-26'),
(19, 'Mai Lan Hương', 'lan.huong.mai19@example.com', '0905123019', 26, 'Da Nang', '2025-03-01'),
(20, 'Cao Anh Dũng', 'anh.dung.cao20@example.com', '0905123020', 38, 'Can Tho', '2025-03-04'),
(21, 'Đoàn Bích Ngọc', 'bich.ngoc.doan21@example.com', '0905123021', 22, 'Ha Noi', '2025-03-07'),
(22, 'Hà Trọng Nhân', 'trong.nhan.ha22@example.com', '0905123022', 31, 'Da Nang', '2025-03-10'),
(23, 'Lưu Cẩm Tú', 'cam.tu.luu23@example.com', '0905123023', 25, 'Ho Chi Minh', '2025-03-13'),
(24, 'Thái Đức Thọ', 'duc.tho.thai24@example.com', '0905123024', 36, 'Hai Phong', '2025-03-16'),
(25, 'Châu Hồng Nhung', 'hong.nhung.chau25@example.com', '0905123025', 23, 'Nha Trang', '2025-03-19'),
(26, 'Võ Thành Đạt', 'thanh.dat.vo26@example.com', '0905123026', 28, 'Da Nang', '2025-03-22'),
(27, 'Kiều Diễm My', 'diem.my.kieu27@example.com', '0905123027', 24, 'Hue', '2025-03-25'),
(28, 'Tô Hữu Phước', 'huu.phuoc.to28@example.com', '0905123028', 34, 'Ha Noi', '2025-03-28'),
(29, 'Mạc Kim Ngân', 'kim.ngan.mac29@example.com', '0905123029', 21, 'Ho Chi Minh', '2025-04-01'),
(30, 'Quách Hoàng Long', 'hoang.long.quach30@example.com', '0905123030', 27, 'Da Nang', '2025-04-05')

--query dữ liệu 
SELECT * FROM users 

SELECT user_id, full_name, email FROM users 

--1. Lọc dữ liệu 
SELECT * FROM users 
WHERE city = 'Ho Chi Minh'

--lọc những người ở HCM và > 30 tuổi
SELECT * FROM users 
WHERE city = 'Ho Chi Minh' AND age > 25

--lọc những người có họ Nguyễn
--'Nguyễn%': họ nguyễn, sau nguyễn là gì cũng lấy 
SELECT * FROM users
WHERE full_name LIKE 'Nguyễn%'

--lọc những người tên tuấn 
SELECT * FROM users 
WHERE full_name LIKE '%Anh'

--lọc những người có lót 'thị'
SELECT * FROM users 
WHERE full_name LIKE '%Thị%'

--sắp xếp tăng dần về tuổi 
--ASC: tăng dần; DESC: giảm dần 
SELECT * FROM users 
--WHERE full_name LIKE 'Nguyễn%' -> nếu muốn thêm điều kiện khác (họ nguyễn)
ORDER BY age ASC 

--lọc những người có độ tuổi từ 30-40
SELECT * FROM users
--cách 1: BETWEEN...AND
--WHERE age BETWEEN 30 AND 40 
--cách 2: dùng toán tử so sánh
-- 30 <= age <= 40
-- 30 <= age AND age <= 40
WHERE 30 <= age AND age <= 40
ORDER BY age ASC 
LIMIT 4 --lấy 4 người đầu tiên

--lấy những người có tuổi lớn nhất 
--query lồng nhau 
--b1: tìm tuổi lớn nhất
--b2: lọc người tuổi lớn nhất 
--viết query từ b2->b1
SELECT * FROM users
WHERE age = (SELECT MAX(age) FROM users)

SELECT * FROM users
WHERE age = (SELECT MIN(age) FROM users)
ORDER BY full_name ASC

--Lọc những người thuộc thành phố đà nẵng, sài gòn 
SELECT * FROM users 
WHERE city in ('Ho Chi Minh', 'Da Nang')
ORDER BY city ASC

--thống kê tuổi 
--MAX/MIN, COUNT, SUM, AVG
--GROUP BY
--HAVING: chỉ dùng cho các column dùng 5 hàm trên 
--vì kết quả khi dùng những hàm trên là 1 dữ liệu 
SELECT COUNT(*) AS thong_ke, age AS tuoi FROM users 
--thống kê những người trên 30 
WHERE age >=30 --chung thì dùng where 
GROUP BY age 
--dùng HAVING
HAVING COUNT (*) >= 2 --hàm tạm thì dùng having
ORDER BY thong_ke ASC


