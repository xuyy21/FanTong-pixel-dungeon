# v4.0.1 / v4.0.2 同步记录

同步日期：2026-10-16。

## 来源与范围

- 来源仓库：`D:\SPD\evans\shattered-pixel-dungeon`，仅只读访问。
- 本地起点：`299d067f`，同步前工作区干净。
- 基准 v4.0.0：`2bb34a4e91d29c8785a9363cad6ddfe5122b1d4f`。
- v4.0.1：`e9defd0444c96d2fce3de5ec297c3398be8b7c55`，38 个提交。
- v4.0.2：`57a4e06a4caf162446d1c28caa7983f0493fecf0`，10 个提交。
- 按用户确认，同步 `v4.0.0..v4.0.2` 全部 48 个提交的最终净变化，涉及 128 个上游文件；中间发布版本号与临时测试代码不逐次引入。
- 改动留在当前工作区，未创建 Git 提交、未推送。

## 用户裁定

| 项目 | 处理结果 |
| --- | --- |
| 水晶附魔耐久 | 上游总耐久为 100，但消耗公式为 `1f/avgUses`。按用户决定改为 `100f/avgUses`，使 +0 近战武器约 50 次、+6 及以上约 30 次，灵能弓约 50 次；次数以正常攻速、未计自修复为基准。其余水晶附魔改动照常同步。 |
| 应用版本 | `appVersionName = '4.0.2-based-0.5.5'`，保留 `appVersionCode = 930` 和本地应用名称。 |
| 符石贴图 | 保留本地 12 种符石与匹配的占位图，不引入新版符石高光和占位图形状修改（`1c5455fff`、`42b22f2a3`）。本地 `assets/items/items.png` 完整保留。 |

## 合并与本地适配

- 以 v4.0.0、当前本地文件、v4.0.2 进行三方比较，保留本地定制内容。
- 同步小恶魔宝库的难度调整、入口治疗药水、敌人移动残影、门特效、Boss 行为、音效及读档崩溃修复。
- 同步附魔平衡、持续伤害预览、血杯死亡概率、武器充能、投掷物动量、诅咒哨卫法杖、快捷栏、手柄输入、陷阱生成、地图边界等修复。
- 城市 Boss 修复映射至本地重命名后的 `CityBossLevel_DwarfKing.java`。
- 上游 `avoidsHallways` 改名为 `avoidsClosedSpaces` 后，同时更新本地 `PrisonBossLevel_Warden.java` 的引用；保留该 Boss 自定义陷阱生成行为。
- `Mob.java` 保留本地 `Destiny` 导入及相关功能；`EscapeCrystal.java` 保留本地 `sprites.itemsprites` 包路径。
- `interfaces/icons.png` 仅同步调查气泡的 8×8 图块（16,88），逐像素验证其余区域完整保留，包括本地食物包图标。
- 保留本地繁体译文：封锁楼层说明已包含被动回复限制；香炉提示已有句号；日志译文已表达修正后的含义。这三个文件没有净变化。其他上游翻译与拼写修正已同步。
- 同步 Android 多余权限移除、iOS 最低版本 13.0、上游更新日志和 Fastlane 发布说明。
- 背包容量、移动端翻页、桌面滚动和六背包选择图标的代码没有改动。

上游 128 个路径中，3 个繁体文本文件无需净修改，1 个物品贴图按用户决定跳过；其余 124 个路径已同步或适配。此外更新 1 个本地专有文件 `PrisonBossLevel_Warden.java`。合计 125 个代码、资源和发布说明文件发生变化，另有本同步记录。

## 验证

- 同步前：`:core:compileJava :desktop:compileJava --offline --console=plain` 成功。
- 同步后：`:core:compileJava :desktop:compileJava :android:assembleDebug --offline --console=plain` 成功。
- `git diff --check` 通过，源文件无合并冲突标记。
- 改动路径与来源清单一致，额外改动仅为必要的 Warden 陷阱字段适配及本记录。
- 验证调查气泡以外的图标像素、本地物品贴图及背包相关代码保持原样。
- Android 调试包：`android/build/outputs/apk/debug/android-debug.apk`。
- 尚未进行游戏内操作与旧存档实测；Windows 环境未构建 iOS。

## 本地审计材料

`build/upstream-sync-4.0.2/`（Git 已忽略的构建目录）保留：

- `commits.txt`：全部 48 个来源提交。
- `upstream.patch`：上游完整二进制差异。
- `base.zip`、`upstream.zip`：两个版本的相关文件快照。
- `original/`：同步前被修改文件的备份。
- `inventory.json`、`applied.json`：逐文件比较与处理结果。

这些文件属于临时构建材料，清理构建目录后会消失；长期来源与裁定记录以本文为准。
