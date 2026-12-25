# web-demo

基于 `vnpay-admin` 提取精简的单体 **JDK 8 + Spring Boot 2.3.3.RELEASE + MyBatis-Plus 3.5.0** 公司配置 CRUD 示例项目。

## 快速启动

1. 执行建表脚本 `src/main/resources/db/init.sql` 初始化 `vnpay_demo` 库及 `vnpay_corporation_info`、`vnpay_corporation_config` 表。
2. 按需修改 `src/main/resources/application-dev.yml` 中的数据库连接参数（支持环境变量 `DB_HOST`、`DB_PORT`、`DB_NAME`、`DB_USERNAME`、`DB_PASSWORD`）。
3. 编译运行：

```bash
mvn clean compile -o
mvn spring-boot:run
```

## 公司配置接口清单

基础路径：`/web/corporationConfig`

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| `GET` | `/selectCorporationConfig?corpId=1` | 查询单个公司配置信息 |
| `POST` | `/page` | 分页查询公司配置列表 |
| `POST` | `/addCorpConfig` | 新增公司配置 |
| `POST` | `/updateCorpConfig` | 修改单个公司配置 |
| `POST` | `/deleteCorpConfig?id=1` | 逻辑删除公司配置 |
| `POST` | `/batchUpdateCorpConfig` | 批量修改公司代付/代收/提现通道配置 |
| `GET` | `/selectPaymentCallbackCorporations` | 查询开启代付回调的公司列表 |
| `POST` | `/batchEnablePaymentCallback` | 批量保存开启代付回调的公司（全量覆盖） |
