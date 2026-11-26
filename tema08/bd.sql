SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS pmdm
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE pmdm;

CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    plataforma VARCHAR(50) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO videojuegos (nombre, plataforma, imagen) VALUES
('Minecraft', 'PC', 'https://picsum.photos/id/1011/300/300'),
('The Legend of Zelda', 'Nintendo Switch', 'https://picsum.photos/id/1015/300/300'),
('Super Mario Kart 8 Deluxe', 'Nintendo Switch', 'https://picsum.photos/id/1016/300/300'),
('Fortnite', 'PC', 'https://picsum.photos/id/1020/300/300'),
('GTA V', 'PC', 'https://picsum.photos/id/1024/300/300'),
('FIFA', 'PlayStation', 'https://picsum.photos/id/1025/300/300'),
('Pokémon', 'Nintendo Switch', 'https://picsum.photos/id/1035/300/300'),
('Dead by Daylight', 'PC', 'https://picsum.photos/id/1039/300/300');