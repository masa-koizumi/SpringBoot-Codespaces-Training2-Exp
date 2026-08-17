DROP TABLE IF EXISTS loans;
DROP TABLE IF EXISTS assets;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    password VARCHAR(100),
    role VARCHAR(20) -- ★ ここを追加！これがないと data.sql でエラーになります
);

CREATE TABLE assets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    status VARCHAR(20),
    location VARCHAR(100) -- ★ 追加：保管場所
);

CREATE TABLE loans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    asset_id BIGINT,
    user_id BIGINT,
    loan_date DATE,
    period_days INTEGER,
    CONSTRAINT fk_asset FOREIGN KEY (asset_id) REFERENCES assets(id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);
