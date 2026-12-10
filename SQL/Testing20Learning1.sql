--Ctrl + / 
-- NOTE: After pausing the code, you must save.
-- 1. database: cơ sở dữ liệu 
-- tập hợp các dữ liệu của một website
-- 2. Table: 
-- đại diện cho đội tượng bất kỳ 
-- ex: user, film, booking 
-- 3. Column - cột - thuộc tính của đối tượng 
-- đại diện thuộc tính, đặc điểm của đối tượng(tên, tuổi, gender,...)
-- 4. Row - Hàng - đại diện đối tượng
-- ex: 1 đối tượng user(id, fullName, gender, email,...)

-- Cú pháp create Table
-- LƯU Ý: tạo table chỉ làm 1 lần, lần sau sẽ bị trùng -> lỗi 
-- QUY TẮC ĐẶT TÊN: 
-- Tên nên đặt theo snake case(các tiếng cách nhau bằng _)
-- Tên không đặt trùng các keyword của SQL
-- Kí tự đầu tiên không được là số
-- Không được chứa kí tự đặt biệt 
CREATE TABLE users(
	-- tạo column
	-- <tên column> <kiểu dữ liệu> <ràng buộc(nếu có)>
	id integer not null, 
	full_name varchar(50) not null, 
	email varchar(100) not null, 
	phone varchar(20), 
	age integer check(age > 7)
)

-- Các kiểu dữ liệu trong SQL 
-- Số: số thực, số nguyên 
-- Chữ: varchar, char, text...

-- Ràng buộc dữ liệu 
-- Đảm bảo tính đúng đắn dữ liệu 
-- Hạn chế lưu dữ liệu rác 
-- 1. khóa chính (primary key)
-- 2. khóa ngoại (foreign key)
-- 3. not null - column không được để trống
-- 4. unique - dữ liệu không được trùng trong table 
-- 5. check - kiểm tra ràng buộc dữ liệu (ex: check(age > 7))
-- 6. default - tự tạo dữ liệu mặc định 

CREATE TABLE products(
	-- mỗi lần tạo table mới
	-- phải có column là khóa chính 
	-- khóa chính thường để sql tự tạo dữ liệu, để tránh việc trùng id 
	
	id integer generated always as identity primary key, 
	name varchar(200) not null, 
	price integer not null check (price > 0), 
	stock integer default 0 check (stock >= 0), 
	created_at timestamp not null default current_timestamp	
)

-- LƯU Ý: khi bị sai tên table, column, sai dự liệu
-- không nên xóa table->sẽ bị mất data 
-- phải dùng alter table để sửa 
-- 1. đổi tên table 
-- 2. thêm cột
-- 3. xóa cột
-- 4. đổi tên cột
-- 5. đổi kiểu dữ liệu trong cột 
-- 6. xóa/thêm ràng buộc 

-- 1. đổi tên table users -> người dùng 
ALTER TABLE users RENAME TO nguoiDung
ALTER TABLE nguoiDung RENAME TO nguoi_dung

-- 2. thêm cột
ALTER TABLE nguoi_dung ADD COLUMN password varchar(100)

-- 3. xóa cột 
-- Dùng DROP - Database, table, column
-- Dùng DELETE - Data 
ALTER TABLE nguoi_dung DROP COLUMN password 

-- 4. đổi tên cột
ALTER TABLE nguoi_dung RENAME COLUMN full_name TO ho_ten

-- 5. đổi kiểu dữ liệu trong cột 
ALTER TABLE nguoi_dung ALTER COLUMN full_name TYPE varchar(300)

-- 6. xóa/thêm ràng buộc
ALTER TABLE nguoi_dung ALTER COLUMN ho_ten DROP NOT NULL 
ALTER TABLE nguoi_dung ALTER COLUMN ho_ten SET NOT NULL 

-- Tạo dữ liệu 
-- Set primary key cho table nguoi_dung
ALTER TABLE nguoi_dung ADD PRIMARY KEY (id)
ALTER TABLE nguoi_dung ALTER COLUMN id ADD generated always as identity
INSERT INTO nguoi_dung (ho_ten, email, phone, age) values
('Nguyen van a', 'fuw@gmail.com', '130183201', 33), 
('Nguyen van b', 'hfiw@gmail.com', '2193719', 22)

-- để xem data: 
-- cách 1: click phải vào table -> View/edit data -> all rows
-- cách 2: dùng code để hiển thị dữ liệu 
SELECT * FROM nguoi_dung





