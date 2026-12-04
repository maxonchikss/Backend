USE appDB;

DROP TABLE IF EXISTS records;
DROP TABLE IF EXISTS artists;

CREATE TABLE artists (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         country VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE records (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         title VARCHAR(100) NOT NULL,
                         year INT NOT NULL,
                         price DECIMAL(10, 2) NOT NULL,
                         artist_id INT,
                         FOREIGN KEY (artist_id) REFERENCES artists(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO artists (name, country) VALUES
                                        ('Captain Hollywood Project', 'Germany'),
                                        ('Haddaway', 'Germany'),
                                        ('Aqua', 'Denmark'),
                                        ('Snap!', 'Germany'),
                                        ('Sandra', 'Germany'),
                                        ('Masterboy', 'Germany'),
                                        ('Magic Affair', 'Germany');

INSERT INTO records (title, year, price, artist_id) VALUES
                                                        ('More and More', 1993, 25.99, 1),
                                                        ('All I Want', 1993, 24.99, 1),
                                                        ('What Is Love', 1993, 29.99, 2),
                                                        ('Life', 1993, 22.99, 2),
                                                        ('Aquarium', 1997, 34.99, 3),
                                                        ('Rhythm Is a Dancer', 1992, 27.99, 4),

                                                        ('The Power', 1990, 26.99, 4),
                                                        ('Maria Magdalena', 1985, 31.99, 5),
                                                        ('Feel the Heat of the Night', 1994, 23.99, 6),
                                                        ('Omen III', 1994, 28.99, 7);
CREATE TABLE pdf_files (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           filename VARCHAR(255) NOT NULL,
                           content_type VARCHAR(100) NOT NULL,
                           data LONGBLOB NOT NULL,
                           uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE sales (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       sale_date DATE NOT NULL,
                       artist VARCHAR(100) NOT NULL,
                       album VARCHAR(100) NOT NULL,
                       price DECIMAL(10, 2) NOT NULL,
                       sales_count INT NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE SPRING_SESSION (
                                PRIMARY_ID CHAR(36) NOT NULL,
                                SESSION_ID CHAR(36) NOT NULL,
                                CREATION_TIME BIGINT NOT NULL,
                                LAST_ACCESS_TIME BIGINT NOT NULL,
                                MAX_INACTIVE_INTERVAL INT NOT NULL,
                                EXPIRY_TIME BIGINT NOT NULL,
                                PRINCIPAL_NAME VARCHAR(100),
                                CONSTRAINT SPRING_SESSION_PK PRIMARY KEY (PRIMARY_ID)
) ENGINE=InnoDB ROW_FORMAT=DYNAMIC;

CREATE UNIQUE INDEX SPRING_SESSION_IX1 ON SPRING_SESSION (SESSION_ID);
CREATE INDEX SPRING_SESSION_IX2 ON SPRING_SESSION (EXPIRY_TIME);
CREATE INDEX SPRING_SESSION_IX3 ON SPRING_SESSION (PRINCIPAL_NAME);

CREATE TABLE SPRING_SESSION_ATTRIBUTES (
                                           SESSION_PRIMARY_ID CHAR(36) NOT NULL,
                                           ATTRIBUTE_NAME VARCHAR(200) NOT NULL,
                                           ATTRIBUTE_BYTES BLOB NOT NULL,
                                           CONSTRAINT SPRING_SESSION_ATTRIBUTES_PK PRIMARY KEY (SESSION_PRIMARY_ID, ATTRIBUTE_NAME),
                                           CONSTRAINT SPRING_SESSION_ATTRIBUTES_FK FOREIGN KEY (SESSION_PRIMARY_ID) REFERENCES SPRING_SESSION(PRIMARY_ID) ON DELETE CASCADE
) ENGINE=InnoDB ROW_FORMAT=DYNAMIC;