CREATE TABLE metric_def(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) not NULL UNIQUE,
    name VARCHAR(100) not NULL,
    unit VARCHAR(20),
    category VARCHAR(50),
    enabled INT DEFAULT 1,
    sort_order INT DEFAULT 0
);

CREATE TABLE metric_data(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    metric_id BIGINT NOT NULL,
    dept_name VARCHAR(100) NOT NULL,
    stat_date DATE NOT NULL,
    value DECIMAL(12,2)NOT NULL,
    UNIQUE KEY uk_metric_dept_date(metric_id,dept_name,stat_date)
);

CREATE TABLE sys_config(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    config_key VARCHAR(100) NOT NULL UNIQUE,
    config_value VARCHAR(500),
    remark VARCHAR(255)
);

ALTER TABLE users ADD COLUMN role VARCHAR(20) DEFAULT 'viewer';

INSERT INTO metric_def(code,name,unit,category,enabled,sort_order)values('sales_amount', '总销售额', '元', '经营', 1, 1),('order_count',  '总订单量', '单', '经营', 1, 2),('yield_rate',   '良品率',   '%',  '生产', 1, 3),('headcount',    '在职人数', '人', '人力', 1, 4);
INSERT INTO sys_config(config_key,config_value,remark)values ('dashboard_title', '企业数据看板', '看板页标题'),('refresh_seconds', '60', '看板自动刷新间隔（秒）'),('default_dept', '全部', '默认部门筛选');
