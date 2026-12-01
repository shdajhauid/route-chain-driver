# 路链司机端

Android 顺风车行程与智能顺路订单推荐原型，首版基于 **Kotlin + Jetpack Compose + 高德地图 SDK**。

## 首版范围

- 行程录入：起点、终点、出发时间、绕行限制
- 地图页面：高德地图、路线展示占位
- 智能订单列表：顺路评分、绕行距离、预计增加时间
- 订单详情：路线影响、时间冲突、人工确认接单入口
- 平台适配预留：哈啰、滴答、滴滴、高德

首版不读取其他应用账号、不模拟点击、不绕过平台风控，平台接入将按官方授权方式实现。

## 本地开发

1. 安装 Android Studio 与 JDK 17。
2. 在项目根目录的 `local.properties` 中配置：

```properties
sdk.dir=/你的/Android/sdk
AMAP_API_KEY=你的高德Android Key
```

3. 不要提交 `local.properties` 或正式密钥。
4. 使用 Gradle 同步并运行 `app` 模块。
