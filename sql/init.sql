
-- MySQL初始化脚本
-- 创建数据库和Nacos配置表

-- 创建claude_order数据库
CREATE DATABASE IF NOT EXISTS claude_order DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建claude_product数据库
CREATE DATABASE IF NOT EXISTS claude_product DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建nacos_config数据库
CREATE DATABASE IF NOT EXISTS nacos_config DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE nacos_config;

-- Nacos配置表（简化版）
CREATE TABLE IF NOT EXISTS config_info (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data_id VARCHAR(255) NOT NULL,
    group_id VARCHAR(128) NOT NULL DEFAULT 'DEFAULT_GROUP',
    content LONGTEXT,
    md5 VARCHAR(32) DEFAULT NULL,
    gmt_create DATETIME DEFAULT CURRENT_TIMESTAMP,
    gmt_modified DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_configinfo_datagrouptenant (data_id, group_id, tenant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;