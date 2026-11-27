# attackSkill / defenseSkill 迁移记录

已将固定基础命中值移入 Char 继承字段；Hero、Mob、武器修正和状态修正读取 baseAttackSkill / baseDefenseSkill。Bee、Mimic、Wraith、TormentedSpirit、LightAlly、ShadowAlly、EarthGuardian、RockGuardian 和 Animate_Armor 在原有配置或等级调整入口同步基础值。PlantMonster 在创建时设置基础命中，与其已有的楼层闪避初始化方式保持一致。

NPC 的无限闪避仍通过 defenseSkill 方法直接返回基础字段，以保留绕过 Mob 偷袭、麻痹等判定的原有行为。Elemental / NewbornFireElemental 的普通命中值已经移入字段，召唤形态的楼层计算暂时保留。

## 保留动态逻辑，需决定同步时机的情况

以下代码仍沿用原来的实时计算。将它们直接改为初始化赋值会改变跨楼层、英雄升级或委托对象更新后的表现，因此没有替用户决定。

路径均相对于 `core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/`。

| 文件 / 子类 | 保留的计算 | 需要明确的行为 |
| --- | --- | --- |
| actors/hero/abilities/Ratmogrify.java / TransmogRat | `original.attackSkill(target)` | 是否继续委托原怪物完整命中计算，还是复制基础值；复制会失去原怪物的目标、武器和状态修正。 |
| actors/mobs/Elemental.java / Elemental | 召唤形态命中随 `Dungeon.scalingDepth()` 变化 | 是否只在 `setSummonedALly()` 时同步，或继续跟随当前楼层。 |
| actors/mobs/Piranha.java / Piranha | 命中 `20 + Dungeon.depth * 2` | 是否改为创建时楼层，或在换层时同步。 |
| actors/mobs/Statue.java / Statue | 楼层基础命中乘武器准确率 | 楼层基础值的同步时机；武器修正应继续实时保留。 |
| actors/mobs/npcs/MirrorImage.java / MirrorImage | 英雄等级命中与闪避，叠加装备、戒指修正 | 基础值何时跟随英雄升级；原闪避字段为乘法系数 1，不能直接替换为英雄闪避值，否则会重复相乘。 |
| actors/mobs/npcs/PrismaticImage.java / PrismaticImage | 英雄等级命中与闪避，叠加戒指、护甲修正 | 同 MirrorImage，且读档后 hero 对象可能尚未解析。 |
| items/armor/EX_glyphs/WaterMoon.java / WaterMirror | 闪避随楼层和自身 level 变化 | 自身 level 有 setLevel，但跨楼层部分没有统一同步入口。 |
| items/artifacts/CloakOfShadows.java / Shadow_Bat | 命中、闪避随楼层变化，并应用共享戒指修正 | 楼层基础值的同步时机；共享戒指和 Focus 等状态修正应继续实时保留。 |
| items/artifacts/DriedRose.java / GhostHero | 命中实时读取英雄等级，再应用武器修正 | 可以放入 updateRose，但该方法按行动更新，会改变英雄升级后、幽灵下次行动前的数值。 |
| items/wands/WandOfGnollKing.java / MirrorGnoll | 命中、闪避随当前 scalingDepth 变化 | setLevel 控制的是伤害等级，不等于楼层；是否增加独立的楼层同步入口。 |
| items/wands/WandOfWarding.java / Ward | tier > 3 时在闪避查询中刷新楼层闪避 | 是否只在升级或换层时同步；低 tier 的字段行为需维持。 |
| levels/rooms/special/SentryRoom.java / Sentry | 命中随当前 depth 变化 | 是否可以固定为房间创建时楼层。无限闪避已改为字段。 |
| runes/spells/BeanSoldier.java / Soldier | 命中随当前 scalingDepth 变化 | 是否固定在生成时，或为跨层增加同步入口。 |
| runes/spells/HeavenEye.java / Eye | 闪避随当前 scalingDepth 变化 | 同上。固定命中 0 已迁入字段。 |
| runes/spells/Junior_Phantom.java / Phantom | 闪避随当前 scalingDepth 变化 | 同上。固定命中 0 已迁入字段。 |
| runes/spells/Senior_Phantom.java / Phantom | 闪避随当前 scalingDepth 变化 | 同上。固定命中 0 已迁入字段。 |

## 存档兼容

- Char 优先读取新键 `attackskill` / `defensekill`，否则读取 Hero 的旧键 `attackSkill` / `defenseSkill`；两者都没有时保留初始化值。
- LightAlly、ShadowAlly、EarthGuardian、RockGuardian 兼容旧的专用闪避键，并由旧闪避重建旧命中。
- Bee、Wraith、TormentedSpirit、Animate_Armor 恢复等级后保留新存档中的命中 / 闪避值，避免配置入口覆盖保存值。
- 沿用用户已加入的 `defensekill` 拼写，以免破坏使用该键的存档。

## 验证

- `:core:compileJava --offline` 通过。
- 本地临时验证程序通过 24 项断言，覆盖 Char 字段、新旧键、Bee / Wraith / TormentedSpirit 等级同步及保存值恢复、ShadowAlly 旧专用键兼容。
- 无图形初始化的普通怪物实例化曾因 Gdx.files 未初始化失败；后续验证使用不依赖图形资源的角色，未执行完整游戏内战斗回归。
- `git diff --check` 通过。
