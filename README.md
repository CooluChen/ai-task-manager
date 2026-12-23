# ai-task-manager

基于 Spring Boot 2.7.18 的内存任务管理 REST API，目标 Java 版本为 1.8。

## 运行

使用 JDK 8 和 Maven 执行

```bash
mvn test
mvn spring-boot:run
```

默认访问地址为 `http://localhost:8080`。任务仅保存在当前进程内，重启后数据会丢失。时间戳使用服务器本地时间。

## 接口

| 方法 | 路径 | 功能 | 成功状态 |
|---|---|---|---|
| POST | /api/tasks | 创建任务 | 201 |
| GET | /api/tasks | 查询列表 | 200 |
| GET | /api/tasks/{id} | 查询详情 | 200 |
| PUT | /api/tasks/{id} | 更新任务 | 200 |
| PATCH | /api/tasks/{id}/status | 修改状态 | 200 |
| DELETE | /api/tasks/{id} | 删除任务 | 204 |
| GET | /api/tasks/statistics | 任务统计 | 200 |

创建示例

```json
{
  "title": "完成任务管理 API",
  "description": "实现第一阶段功能",
  "priority": "HIGH",
  "dueDate": "2027-01-05"
}
```

标题必填，最多 200 字符。描述可选，最多 2000 字符。优先级为 LOW、MEDIUM、HIGH，默认为 MEDIUM。截止日期可选，格式为 YYYY-MM-DD。创建时状态为 TODO。

PUT 使用相同的可编辑字段，标题必填，省略描述和截止日期会清空对应字段，省略优先级会重置为 MEDIUM。状态保持不变。

修改状态请求体示例

```json
{"status": "IN_PROGRESS"}
```

状态可选 TODO、IN_PROGRESS、COMPLETED，允许直接切换。

列表支持可选的 `status` 和 `priority` 参数，按创建时间倒序返回数组。统计返回 total、todo、inProgress、completed。

参数错误返回 400，任务不存在返回 404。错误响应包含 status、message、path。
