# 主项目：企业数据看板 / 业务指标管理系统

## 表结构
- users(id, username, password, role)  -- 已有，加 role 列，admin/viewer
- metric_def(id, code, name, unit, category, enabled, sort_order)
- metric_data(id, metric_id, dept_name, stat_date, value)
  唯一约束 UNIQUE(metric_id, dept_name, stat_date)
- sys_config(id, config_key, config_value, remark)

## 建表 SQL（TODO1：把每列类型填上，周四直接执行）
-- 类型提示：id 用 BIGINT 主键自增；code/name/unit/category/dept_name 用 VARCHAR；
-- enabled/sort_order 用 INT；stat_date 用 DATE；value 用 DECIMAL(12,2)；
-- config_key/config_value/remark 用 VARCHAR
CREATE TABLE metric_def (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(50) NOT NULL UNIQUE,
  name VARCHAR(100) NOT NULL,
  unit VARCHAR(20),
  category VARCHAR(50),
  enabled INT DEFAULT 1,
  sort_order INT DEFAULT 0
);
CREATE TABLE metric_data (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  metric_id BIGINT NOT NULL,
  dept_name VARCHAR(100) NOT NULL,
  stat_date DATE NOT NULL,
  value DECIMAL(12,2) NOT NULL,
  UNIQUE KEY uk_metric_dept_date (metric_id, dept_name, stat_date)
);
CREATE TABLE sys_config (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  config_key VARCHAR(100) NOT NULL UNIQUE,
  config_value VARCHAR(500),
  remark VARCHAR(255)
);
ALTER TABLE users ADD COLUMN role VARCHAR(20) DEFAULT 'viewer';

## 接口清单

（TODO2：把材料里接口清单表抄进来，16 个接口，方法+路径+参数+权限）

| 方法 + 路径 | 干什么 | 参数 | 谁能调 |
|---|---|---|---|
| POST /api/auth/login | 登录拿 token（复用现有逻辑） | body: username, password | 所有人 |
| POST /api/auth/register | 注册（复用现有逻辑） | body: username, password | 所有人 |
| POST /api/auth/logout | 退出删 token | header: Authorization | 登录后 |
| GET /api/dashboard/overview | KPI 卡片数据：总销售额、总订单量、平均良品率、在职人数 | startDate, endDate, dept（可选） | 登录后 |
| GET /api/dashboard/trend | 趋势折线：某指标按天的数据 | metricCode, dept（可选）, startDate, endDate | 登录后 |
| GET /api/dashboard/dept-share | 部门占比饼图：某指标各部门合计 | metricCode, startDate, endDate | 登录后 |
| GET /api/dashboard/dept-ranking | 部门排名柱状：某指标各部门数值排序 | metricCode, statDate | 登录后 |
| GET /api/dashboard/dept-detail | 一级下钻：点某部门柱子，看它最近 7 天明细 | metricCode, dept | 登录后 |
| GET /api/metrics | 指标定义列表（配置页） | category（可选）, keyword（可选） | 登录后 |
| POST /api/metrics | 新增指标定义 | body: code, name, unit, category | admin |
| PUT /api/metrics/{id} | 改指标定义（包括启用/停用） | body 同上 + enabled | admin |
| DELETE /api/metrics/{id} | 删指标定义 | 路径 id | admin |
| GET /api/configs | 配置列表 | 无 | 登录后 |
| PUT /api/configs/{id} | 改配置值 | body: configValue | admin |
| POST /api/dashboard/generate | 手动触发：生成最近 30 天示例数据（定时任务调的是同一套逻辑） | 无 | admin |
| GET /api/ai/summary | AI 摘要（副线功能，最后做）：把 KPI 数据拼 Prompt 返回 | startDate, endDate | 登录后 |


## 页面与接口对应（TODO3：每个页面元素调哪个接口，填完）
- KPI 卡片 -> GET /api/dashboard/overview
- 趋势折线 -> GET /api/dashboard/trend
- 部门占比饼图 -> GET /api/dashboard/dept-share
- 部门排名柱状 -> GET /api/dashboard/dept-ranking
- 点柱子下钻明细 -> GET /api/dashboard/dept-detail
- 指标配置页 -> GET /api/metrics,POST /api/metrics、PUT /api/metrics/{id}、DELETE /api/metrics/{id}
- 系统配置 -> GET /api/configs（读）+ PUT /api/configs/{id}（改）

## 周四冷写顺序
建表 SQL -> 实体类 -> Mapper -> Service -> Controller（后端空文件冷写）
Vue 给框架填：登录页复用 -> 看板页（照 Dashboard.vue 草稿）-> 配置页
