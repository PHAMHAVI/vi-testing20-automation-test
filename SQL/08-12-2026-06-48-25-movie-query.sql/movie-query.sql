-- câu 1: liệt kê tên phim, thời lượng và ngày khởi chiếu của phim đang chiếu
SELECT title, duration_min, release_date FROM movies
WHERE status = 'NOW_SHOWING'

-- câu 2: hiển thị email, họ tên, thành phố của những người đang sống ở Đà Nẵng
SELECT * FROM users -- chỉ có email, ko có họ tên, thành phố
SELECT * FROM user_profiles -- full_name (họ tên), city (thành phố)
select * from people -- dư vì 2 table kia đã có đủ thông tin

SELECT u.email AS email, up.full_name AS ho_ten, up.city AS thanh_pho FROM users u
JOIN user_profiles up ON u.id = up.user_id
WHERE up.city = 'Đà Nẵng'
ORDER BY SPLIT_PART(TRIM(up.full_name), ' ', -1) ASC

-- câu 3: rạp CyberCine Nguyễn Trãi  có những phòng chiếu nào, loại phòng gì
-- cinemas
SELECT * FROM cinemas -- tên rạp
-- rooms
SELECT * FROM rooms -- tên phòng chiếu, loại phòng

SELECT c.name AS ten_rap, r.name AS ten_phong_chieu, r.room_type AS loai_phong FROM cinemas c
JOIN rooms r ON c.id = r.cinema_id
WHERE c.name = 'CyberCine Nguyễn Trãi'

-- Phim Biệt đội sao băng thuộc những thể loại nào
-- movies
SELECT * FROM movies -- tên
SELECT * FROM genres -- tên thể loại
SELECT * FROM movie_genres -- table trung gian liên kết movie và genres
-- vì movies và genres chưa có điểm chung

SELECT m.title AS ten_phim, g.name AS the_loai FROM movies m
JOIN movie_genres mg ON m.id = mg.movie_id
JOIN genres g ON mg.genre_id = g.id
WHERE m.title = 'Biệt Đội Sao Băng'

-- Liệt kê đạo diễn, diễn viên của phim 'Mùa hè năm ấy' kèm tên nhân vật


