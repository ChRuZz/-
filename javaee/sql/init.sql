-- 教室信息管理系统
DROP DATABASE IF EXISTS classroom_db;
CREATE DATABASE classroom_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE classroom_db;

CREATE TABLE user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(64) NOT NULL,
    realname VARCHAR(30),
    role VARCHAR(10) DEFAULT 'user',
    phone VARCHAR(15),
    email VARCHAR(50)
);

CREATE TABLE classroom (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    building VARCHAR(30),
    room_no VARCHAR(10),
    capacity INT DEFAULT 50,
    equipment VARCHAR(200),
    status VARCHAR(10) DEFAULT 'idle' COMMENT 'idle/in_use/repair',
    description VARCHAR(200)
);

CREATE TABLE course_schedule (
    id INT AUTO_INCREMENT PRIMARY KEY,
    classroom_id INT,
    course_name VARCHAR(100) NOT NULL,
    teacher VARCHAR(50),
    week_day VARCHAR(10),
    time_slot VARCHAR(20),
    start_week INT DEFAULT 1,
    end_week INT DEFAULT 18,
    FOREIGN KEY (classroom_id) REFERENCES classroom(id)
);

CREATE TABLE equipment_maintain (
    id INT AUTO_INCREMENT PRIMARY KEY,
    classroom_id INT,
    equip_name VARCHAR(50),
    issue VARCHAR(200),
    status VARCHAR(10) DEFAULT 'pending',
    report_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (classroom_id) REFERENCES classroom(id)
);

INSERT INTO classroom(name, building, room_no, capacity, equipment, status) VALUES
('多媒体教室A101','逸夫楼','A101',120,'投影仪/音响/空调','idle'),
('阶梯教室B201','综合楼','B201',200,'投影仪/录播系统','idle'),
('计算机实验室C301','信息楼','C301',60,'电脑60台/投影仪','idle'),
('智慧教室D401','教学楼','D401',40,'交互白板/WiFi6','idle'),
('语音室E501','外语楼','E501',30,'语音设备/耳机','repair');

INSERT INTO course_schedule(classroom_id, course_name, teacher, week_day, time_slot) VALUES
(1,'高等数学','王教授','周一','1-2节'),
(1,'线性代数','李老师','周三','3-4节'),
(2,'大学英语','张老师','周二','1-2节'),
(3,'C语言程序设计','赵教授','周四','5-6节');

INSERT INTO equipment_maintain(classroom_id, equip_name, issue, status) VALUES
(5,'语音设备','耳机无声，需更换','pending');

INSERT INTO user(username, password, realname, role) VALUES
('admin','e10adc3949ba59abbe56e057f20f883e','管理员','admin'),
('zhangsan','e10adc3949ba59abbe56e057f20f883e','张三','user');
