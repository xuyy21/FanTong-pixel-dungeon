package com.shatteredpixel.shatteredpixeldungeon.ui.FTchangeslist;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PrisonWarden;
import com.shatteredpixel.shatteredpixeldungeon.items.food.EyeCake;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.runes.spells.Animate_Armor;
import com.shatteredpixel.shatteredpixeldungeon.scenes.ChangesScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.DM200Sprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.FoodSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RatKingSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.TenguSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ThiefSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.HeroIcon;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.ChangeButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.changelist.ChangeInfo;
import com.watabou.noosa.Image;

import java.util.ArrayList;

public class v0_5_X_FTChanges {
    public static void addAllChanges( ArrayList<ChangeInfo> changeInfos ) {
        add_v0_5_7_Changes(changeInfos);
        add_v0_5_6_Changes(changeInfos);
        add_v0_5_5_Changes(changeInfos);
        add_v0_5_4_Changes(changeInfos);
        add_v0_5_3_Changes(changeInfos);
        add_v0_5_2_Changes(changeInfos);
        add_v0_5_1_Changes(changeInfos);
        add_v0_5_0_Changes(changeInfos);
    }

    public static void add_v0_5_7_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.7", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.SHPX), "同步破碎地牢V4.0.3",
                "同步了破碎的像素地牢V4.0.3的更新内容。具体请看破碎地牢的更新日志。"));

        changes.addButton(new ChangeButton(Icons.get(Icons.CHANGES), "杂项修改",
                "支持多颜色文本，现在物品名称中附魔名会变成对应颜色。\n\n" +
                        "重构了命中与闪避的代码框架。\n\n" +
                        "优化了符术选择窗口的加载逻辑。\n\n" +
                        "优化了三相之力选择元素的逻辑。"));

        changes.addButton(new ChangeButton(new ItemSprite(new EyeCake()), "食物特效",
                "现在新增了一种独特的BUFF类型：食物特效。\n\n" +
                        "英雄同时只能有一种食物特效，而且会像饱腹BUFF一样显示在饱食度条上。饱腹BUFF也变成了一种食物特效\n\n" +
                        "碳烤蝙蝠，大骨浓汤，仰望地牢的效果重做，且都是食物特效。山楂消食片，麻辣兔头，团结乱炖，蝙蝠饼干的效果也改为食物特效。"));
    }

    public static void add_v0_5_6_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.6", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.SHPX), "同步破碎地牢V4.0.2",
                "同步了破碎的像素地牢V4.0.1与V4.0.2的更新内容，保留本地符石贴图。\n\n" +
                        "调整了小恶魔宝库的难度：入口附近增加治疗药水，限制入口附近的清醒敌人种类，并降低部分机关房的压力。改善了宝库中敌人移动的提示、门与首领的视听效果，修复了首领战读档等问题。\n\n" +
                        "加强了水晶、异质、繁茂与腐化附魔。水晶附魔的伤害加成从25%提高至33%；正常攻速下，+0近战武器平均可使用约50次，+6及以上约30次，灵能弓约50次；水晶投掷武器的最大使用次数降为30次。\n\n" +
                        "合入了持续伤害预览、血杯死亡概率、武器充能、投掷物动量、诅咒哨卫法杖、陷阱生成与地图边界等修复，以及快捷栏、手柄操作和翻译改进。"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.STONE_ENCHANT), "多附魔与多刻印",
                "武器与护甲现在可以同时拥有多种附魔或刻印，各效果共同生效，同种效果不会重复添加。物品说明、发光效果、存档以及相关技能与道具已适配。\n\n" +
                        "附魔符石与注魔秘卷可以追加第二个附魔或刻印。EX附魔结晶改为保留原有效果，添加对应的EX效果，添加上限为3个；有多个对应效果时可以自行选择。\n\n" +
                        "不同附魔方式有各自的添加上限；达到该方式的上限且装备已有多个效果时，可以选择替换其中一个，其余效果保留。奥术刻笔现在也可以为武器附魔，其添加上限为1个。\n\n" +
                        "升级时若触发附魔或刻印消除，只随机移除一个效果；若装备带有诅咒效果，成功祛咒时只随机移除一个诅咒效果，保留正面效果。祛邪卷轴则会移除全部诅咒效果。"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.SEAL), "刻印转移",
                "战士的刻印转移天赋现在可以让纹章携带任意一个非诅咒刻印。+1时，贴附纹章携带的刻印的添加上限为1；+2时提高至2，护甲只有一个刻印时可以直接追加。"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.RING_HOLDER), "奥术之戒",
                "为平衡多附魔与多刻印，奥术之戒的附魔与刻印强度倍率由每级乘以1.175调整为每级乘以1.1。"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.BACKPACK), "背包扩容与界面改进",
                "主背包容量扩大至30格，食物包容量扩大至29格。\n\n" +
                        "移动端背包界面增加翻页，PC端背包面板改为滚动显示，并缩小背包种类选择按钮，使其可以同时显示多个背包。"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.GARLAND), "自然头环",
                "自然头环触发有益植物时，现在会给予该植物的守望者效果。\n\n" +
                        "恐药异症挑战下，自然头环不再触发阳春草。"));

        changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.BACKPACK), "测试工具包",
                "开启测试模式并新建游戏时，所有职业都会获得内含22件工具的测试工具包，已有存档不会自动补发。\n\n" +
                        "工具可以生成装备、消耗品、法器、食材与料理，获取料理配方、解锁与载入符文、充能及重置法器冷却，也可以放置怪物、地形、陷阱与气体，查看或调整属性、切换无敌盾、传送楼层与清理背包。\n\n" +
                        "另有自定义武器、反射法杖与扫描光束法杖，方便测试附魔组合与战斗效果。\n\n" +
                        "感谢统计地牢提供测试工具的原始实现。"));

        changes.addButton(new ChangeButton(new Image(Assets.Sprites.SPINNER, 144, 0, 16, 16), Messages.get(ChangesScene.class, "bugfixes"),
                "修复了老魔杖不显示粒子效果的BUG。\n\n" +
                        "修复了法术结晶系列的贴图错位。\n\n" +
                        "售货机现在具有物体属性。\n\n" +
                        "魔术师的咒印不再在复活后保留。"));
    }

    public static void add_v0_5_5_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.5", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton(new ChangeButton(Icons.get(Icons.SHPX), "同步破碎地牢V4.0.0",
                "同步了破碎的像素地牢V4.0.0的更新内容。不过有一小部分改动未合入，如下所示：\n\n" +
                        "- 部分物品的贴图修改，如药剂，卷轴，种子，飞镖。\n" +
                        "- 小恶魔任务支线中种子掉落概率下降的改动。\n" +
                        "- 不能踩枯萎的草触发树肤韧甲以及树肤韧甲数值降低的改动，但是合入了踩植物触发的改动。\n" +
                        "- 不动如山必须纹章触发的改动。\n" +
                        "- 幻象裂镜生成的物品更加透明的改动。\n" +
                        "- 疾速戒指的数值削弱的改动。\n" +
                        "- 敌意符石对BOSS无效的改动。现在在饭桶地牢中依旧有效，但是期间敌人对BOSS的伤害从原来的50%进一步降低到20%。"));

        changes.addButton(new ChangeButton(new Image(Assets.Sprites.SPINNER, 144, 0, 16, 16), Messages.get(ChangesScene.class, "bugfixes"),
                "修复了附魔物品在地上或背包格子中不闪光的BUG。\n\n" +
                        "修复了发芽土豆在有全面净化BUFF时导致闪退的BUG。\n\n" +
                        "给被静止力场作用的敌人额外添加无敌，以免在静止期间可以被远程攻击。\n\n" +
                        "修复阴拒阳留在未触发概率时可以享受+1距离而照样造成伤害\n\n" +
                        "修缮不息之怒的文本的数值错误。修缮不朽骤雨的文本表述，濒死狂暴也需要怒气才能使用。\n\n" +
                        "修复了在已有转职时典狱长不掉落钥匙的BUG。\n\n" +
                        "修复了典狱长一阶段时击杀骷髅也进行计数的BUG。\n\n" +
                        "采用了Ling对于安全键盘输入问题的一个补丁。"));

        changes.addButton( new ChangeButton(new ItemSprite(ItemSpriteSheet.ARTIFACT_SHOES), "自然之履",
                "合入了破碎地牢对于自然之履的充能速度改动，在0~+10级时为0.5~1.5充能每次踩草。但是为了补偿种子种在自身对自然之履的独特性削弱，改为了0.67~1.67充能每次踩草。"));
    }

    public static void add_v0_5_4_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.4", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton( new ChangeButton(new ItemSprite(ItemSpriteSheet.IMPLEMENT_BOOK), "大改法器与符术系统",
                "现在每个法器拥有独立计算的过载和独立存储的符术列表。在一件法器上使用的符术只会积累这件法器上的过载，试验出来的符术也只能由这件法器使用。\n\n" +
                        "每个法器现在会有一个独特的固有符术，固有符术在你获得该法器时自动加入存储，不可以通过符文试验获得。为此新增了6个符术，电电触击与生命混乱从此改为固有符术，神圣之盾也被加入了固有符术。此外，法器在生成时不会再给予粉尘补偿。\n\n" +
                        "如果你已经鉴定了一个符术，你可以在信息模式看到这个符术的符文序列，如果有的话。这样你可以直接在另一件法器上直接花费粉尘抄录。\n\n" +
                        "法器的破解功能的效果改为：删除该法器，将其上存储的符术全部复制一份到背包中的其他法器上，并且消除其他法器的过载，还会给予6个粉尘。\n\n" +
                        "符术施法与试验界面的UI做了一定的改动。\n\n" +
                        "轰轰雷鸣由3阶改为1阶\n\n" +
                        "_注意！！！_作为跨版本存档兼容的方法，仅限此版本，法器拥有_录入_功能，可以将已经鉴定的全部符术免费加入存储。跨版本存档请自便。"));

        changes.addButton( new ChangeButton(new Image(new RatKingSprite()), "鼠王BOSS",
                "与鼠王卫队战斗不再会提供对自然回复封锁的缓解。"));

        changes.addButton( new ChangeButton(new Image(new PrisonWarden.PrisonWardenSprite()), "典狱长BOSS",
                "典狱长在转阶段时会获得一次全面净化效果。"));

        changes.addButton(new ChangeButton(new Image(Assets.Sprites.SPINNER, 144, 0, 16, 16), Messages.get(ChangesScene.class, "bugfixes"),
                "寻觅长枪的单个出售价减为1/3，修复了由于给与一组3个寻觅长枪而导致实际可以卖出3倍预期价格的BUG。\n\n" +
                        "修复了初级重塑与高级重塑只会删除一个投武，导致嬗变后仍可能保留原投武的BUG\n\n" +
                        "修复了鼠王与典狱长的图鉴无法解锁的BUG。\n\n" +
                        "补充了典狱长的挑战加强文本。\n\n" +
                        "修复了莲花玉盘的实际效果与文本不符的BUG，先前其实是缩短逆熵符术的施法时间。"));

        changes.addButton(new ChangeButton(Icons.get(Icons.AUDIO), "贴图框架改动",
                "改动了物品贴图的加载方法，物品贴图不再用单一的items.png存储。为此如果出现物品贴图方面的BUG请及时反馈。"));
    }

    public static void add_v0_5_3_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.3", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton( new ChangeButton(new Image(new RatKingSprite()), "鼠王BOSS",
                "从现在开始，下水道区域尽头的BOSS有50%的概率被鼠王替换。\n\n鼠王本身没有战斗能力，但是你也无法直接伤害它，在处理源源不断的鼠王卫队的同时来一场\"躲鼠鼠\"游戏吧。\n\n也记得寻找5个被藏起来的\"鼠王宝藏\"。"));

        changes.addButton( new ChangeButton(new Image(new PrisonWarden.PrisonWardenSprite()), "典狱长BOSS",
                "从现在开始，监狱区域尽头的BOSS有50%的概率被典狱长替换。\n\n典狱长只是在恪守自己的职责，镇压腐化的囚徒，你未必需要与她斗个你死我活。在典狱长的生命值低于一半后进入二阶段，此时她将不再是你的敌人。"));

        changes.addButton( new ChangeButton(new Image(new TenguSprite()), "天狗BOSS",
                "从现在开始，如果满分击败天狗BOSS，会额外掉落一个手里剑。这是为了与典狱长的奖励相对平衡。"));

        changes.addButton( new ChangeButton(new Image(new Animate_Armor.Animated_Armor_Sprite()), "活化护甲",
                "活化护甲被削弱，攻击力降低。"));

        changes.addButton( new ChangeButton(new ItemSprite(ItemSpriteSheet.RING_HOLDER), "韧性戒指",
                "韧性戒指得到加强，现在可以在损失90.91%的生命值时就可以取得最大效果。"));

        changes.addButton( new ChangeButton(new ItemSprite(ItemSpriteSheet.RUNICASH), "符术鉴定系统",
                "现在可以通过分解戒指获得符文粉尘。\n\n" +
                        "现在也可以拆解未鉴定但是确定无诅咒的武器/护甲/戒指获得符文粉尘，但是这样做的等级收益从每级+2粉尘减为+1粉尘。\n\n" +
                        "预知秘卷不再是鉴定随机6个符文组合，而是给出4个未鉴定符术的其中两个符文。结果会自动记录到备注，但是如果备注达到上限则不会再自动记录。"));
    }

    public static void add_v0_5_2_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.2", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton( new ChangeButton(new Image(new HeroIcon(HeroSubClass.FLETCHER)), "制箭师平衡性调整",
                "现在制箭师使用武装箭时会受到近战武器的攻速倍率修正。\n\n" +
                        "传送箭的冷却从50回合降低至30回合。"
        ));

        changes.addButton(new ChangeButton(new Image(Assets.Sprites.SPINNER, 144, 0, 16, 16), Messages.get(ChangesScene.class, "bugfixes"),
                "修复了电击箭射击单位时还有触发射击空地效果的BUG。\n\n" +
                        "修复了两手准备的附魔强度提升对投武和护甲也生效的BUG\n\n" +
                        "修复了肠粉想象时会触发进食效果的BUG"));

        changes.addButton( new ChangeButton(new Image(new ThiefSprite()), "小偷掉落",
                "从现在开始，疯狂小偷死亡时有33%的概率掉落一堆金币。这不会影响神器与戒指的掉落概率，也不会计入这两者的掉落次数。\n\n疯狂强盗的掉落依旧不包含金币。"));
    }

    public static void add_v0_5_1_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.1", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton( new ChangeButton(new Image(new ItemSprite(ItemSpriteSheet.STUFFED_MEAT)), "制箭师食谱",
                "女猎的第三转职_制箭师_的箭匠秘方的三个食谱已经实装。\n\n" +
                        "一口酥：下一次攻击必定命中。\n\n" +
                        "鲜肉酿：10回合内盟友的攻击会以25%的效率触发箭匠秘方。\n\n" +
                        "蜜糖箭头：20回合nei你的特殊箭矢对盟友不造成伤害，还会治疗其最大生命值的25%。"));
    }

    public static void add_v0_5_0_Changes(ArrayList<ChangeInfo> changeInfos ) {
        ChangeInfo changes = new ChangeInfo("v0.5.0", true, "");
        changes.hardlight(Window.TITLE_COLOR);
        changeInfos.add(changes);

        changes.addButton( new ChangeButton(new Image(new HeroIcon(HeroSubClass.FLETCHER)), "制箭师",
                "女猎的第三转职_制箭师_现已推出！\n\n" +
                        "这个子职可以使用三种特殊箭矢，并且被设计为可以从对近战武器的升级中受益。\n\n" +
                        "测试中，天赋_箭匠秘方_预期给予的食谱均未实装"));

        changes.addButton(new ChangeButton(new Image(Assets.Sprites.SPINNER, 144, 0, 16, 16), Messages.get(ChangesScene.class, "bugfixes"),
                "修复了天堂之眼重复召唤的BUG。"));

        changes.addButton( new ChangeButton(new Image(new DM200Sprite()), "美术优化",
                "更新了饱食度条的UI与部分天赋图标\n\n感谢DM216对饭桶地牢的支持"));

    }
}
