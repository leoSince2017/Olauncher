基于olauncher

https://github.com/tanujnotes/Olauncher

实现个人使用的其他优化功能



issue 1 如果到了晚上10点，则将手机调为灰度模式。

触发：olauncher被切换到前台的时候。olauncher打算打开一个app的时候。检查时间，时间在pm10-am6则触发一次灰度，否则触发一次关闭灰度。

怎么做：

电脑adb授权：

```
adb shell pm grant <包名> android.permission.WRITE_SECURE_SETTINGS
```

实际上是：
``` shell
adb shell pm grant app.olauncher.debug android.permission.WRITE_SECURE_SETTINGS

```

之后 App 里就直接调用：

```
Settings.Secure.putInt(resolver, "accessibility_display_daltonizer_enabled", 1)
Settings.Secure.putInt(resolver, "accessibility_display_daltonizer", 0) // 0=灰度
```

issue 2 跨不同手机显示屏幕使用时间，按时间排序

这需要一个新的view

1. 在pref中新建手机名称，允许设定手机名称（string）。在pref中允许设定远端服务器地址、远端服务器token。
2. 需要整理本手机的应用使用时间，整理成：{ 应用name，应用今天总时间 }，{ 应用name，应用今天总时间} 的列表，发送给服务器。
3. 服务器收到后，根据不同手机名称，覆盖旧的，并且将多个手机的最新的使用时间整合在一起（相加）
4. 任意手机可以取服务器上的手机总时间，在一个新的界面显示。
5. 界面允许给app分类，显示每类时间（服务器新接口，手机新界面）

issue 3 健身时间

到每天的早上、中午、晚上，在上面空白处显示应该健身。

允许填写健身情况，放在app界面上。

