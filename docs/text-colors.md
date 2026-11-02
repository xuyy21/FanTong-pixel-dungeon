# 文本颜色标记

通过 `RenderedTextBlock` 显示的文本（包括消息资源中的文本）可以使用以下标记：

```text
_原有黄色高亮_，**原有黄色高亮**
<red>红色文字</red>
<green>绿色文字</green>
<blue>蓝色文字</blue>
<color=#12ABEF>任意 RGB 颜色</color>
<red>红色<blue>蓝色</blue>恢复红色</red>恢复默认颜色
```

支持的颜色名：`red`、`green`、`blue`、`yellow`、`cyan`、`magenta`、`white`、`black`、`gray`（或 `grey`）、`orange`、`purple`、`pink`。标签和十六进制颜色不区分大小写；自定义颜色必须是六位 RGB。

标签可以跨行，必须正确嵌套。结束标签恢复外层颜色；未关闭的有效开始标签持续到文本末尾。未知标签、无效颜色及无法匹配当前内层颜色的结束标签作为普通文字显示。

颜色标签优先于 `_` / `**` 高亮及控件的整体 `hardlight()` 颜色。退出颜色标签后继续使用原有高亮或默认颜色。`resetColor()` 保留标签指定的颜色。`setHightlighting(false)` 会关闭全部标记解析并显示原始标记。

验证命令：`gradlew.bat :desktop:textColorSmoke`。测试在隐藏窗口中使用实际字体检查颜色、中文换行、嵌套、旧高亮语法及无效标签。
