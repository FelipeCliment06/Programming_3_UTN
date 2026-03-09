CREATE DATABASE IF NOT EXISTS bigdata_db;
USE bigdata_db;

CREATE TABLE IF NOT EXISTS transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

select * from transactions; 

 SELECT user_id, COUNT(*) AS transacciones, 
                   SUM(amount) AS total_gastado,
                   AVG(amount) AS promedio
            FROM transactions
            GROUP BY user_id
            ORDER BY total_gastado DESC
            LIMIT 10;
            
	
    SELECT * from transactions ;