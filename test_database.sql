-- 测试数据库连接和数据
USE mybatis;

-- 检查表是否存在
SHOW TABLES;

-- 查看表结构
DESCRIBE bank_user;

-- 查看所有数据
SELECT * FROM bank_user;

-- 测试查询特定用户
SELECT * FROM bank_user WHERE user = 'admin';

-- 插入测试数据（如果表为空）
INSERT INTO bank_user (user, password, balance) VALUES 
('admin', '123456', 10000.00),
('user1', 'password1', 5000.00),
('user2', 'password2', 3000.00)
ON DUPLICATE KEY UPDATE balance = VALUES(balance); 