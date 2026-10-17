package com.shatteredpixel.shatteredpixeldungeon.desktop;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.shatteredpixel.shatteredpixeldungeon.*;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Rat;
import com.shatteredpixel.shatteredpixeldungeon.custom.buffs.AttributeModifier;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.*;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestMelee;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.TestPotion;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.Image;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blazing;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.watabou.noosa.Game;
import com.watabou.utils.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

/** Runs against real libGDX textures in a hidden window, with isolated settings/save files. */
public class TestModeSmoke {
    private static Throwable failure;
    private static int assertions;

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Test mode smoke checks");
        config.setInitialVisible(false);
        config.setWindowedMode(480, 320);
        config.disableAudio(true);
        config.setPreferencesConfig(args[0], Files.FileType.Absolute);
        new Lwjgl3Application(new ApplicationAdapter() {
            @Override public void create() {
                try {
                    FileUtils.setDefaultFileProperties(Files.FileType.Absolute, args[0] + "/");
                    Game.version = "test";
                    Game.versionCode = 932;
                    new ShatteredPixelDungeon(new DesktopPlatformSupport());
                    checkTools();
                    checkContentLists();
                    checkEffects();
                    checkWindows();
                    System.out.println("TEST MODE SMOKE PASSED: " + assertions + " assertions");
                } catch (Throwable error) { failure = error; }
                finally { Gdx.app.exit(); }
            }
        }, config);
        if (failure != null) throw new AssertionError("Test mode smoke failed", failure);
    }

    private static void require(boolean condition, String description) {
        assertions++;
        if (!condition) throw new AssertionError(description);
    }

    private static void checkTools() throws Exception {
        for (HeroClass heroClass : HeroClass.values()) {
            for (boolean testing : new boolean[]{false, true}) {
                GamesInProgress.selectedClass = heroClass;
                SPDSettings.testing(testing);
                Dungeon.seed = 123456789;
                Dungeon.init();
                TestBag bag = Dungeon.hero.belongings.getItem(TestBag.class);
                require((bag != null) == testing, heroClass + " test-only startup bag");
                if (!testing) continue;
                require(bag.items.size() == 22, heroClass + " receives all 22 tools");
                require(bag.items.size() <= bag.capacity(), "tool bag capacity");
                require(!bag.canHold(new com.shatteredpixel.shatteredpixeldungeon.items.food.Food()), "ordinary items stay outside test bag");
                for (Item tool : bag.items) {
                    require(tool.unique, "cleanup preserves tool: " + tool.getClass());
                    require(!tool.name().contains(Messages.NO_TEXT_FOUND), "tool name: " + tool.getClass());
                    require(!tool.desc().contains(Messages.NO_TEXT_FOUND), "tool description: " + tool.getClass());
                    // Exercise real texture/film combinations, including tools with local item sheets.
                    new com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite(tool);
                }
                Bundle data = new Bundle();
                data.put("bag", bag);
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                require(Bundle.write(data, bytes), "serialize bag");
                TestBag restored = (TestBag) Bundle.read(new ByteArrayInputStream(bytes.toByteArray())).get("bag");
                require(restored != null && restored.items.size() == bag.items.size(), "restore all tools without duplication");
            }
        }
        for (Catalog catalog : Catalog.values()) {
            if (catalog == Catalog.ENCHANTMENTS || catalog == Catalog.GLYPHS) continue;
            for (Class<?> type : catalog.items()) {
                if (Item.class.isAssignableFrom(type)) require(Reflection.newInstance(type) != null, "catalog item: " + type);
            }
        }
        require(TestMelee.generateEnchant(5, 0) != null, "local special enchantments selectable");
        CustomWeapon first = new CustomWeapon();
        CustomWeapon second = new CustomWeapon();
        first.enchant(new Blazing());
        require(first.hasEnchant(Blazing.class, Dungeon.hero) && !second.hasEnchant(Blazing.class, Dungeon.hero), "custom weapon enchantments isolated per item");
        require(first.enchList.size() == 1, "enchantment not duplicated");
    }

    private static void checkWindows() throws Exception {
        Dungeon.level = new com.shatteredpixel.shatteredpixeldungeon.levels.SewerLevel();
        // Build actual settings controls at minimum mobile sizes in both orientations.
        for (boolean landscape : new boolean[]{false, true}) {
            Game.width = landscape ? 480 : 270;
            Game.height = landscape ? 320 : 450;
            Game.density = 1;
            SPDSettings.interfaceSize(0);
            SPDSettings.landscape(landscape);
            com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene scene =
                    new com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene();
            scene.create();
            TestBag bag = Dungeon.hero.belongings.getItem(TestBag.class);
            for (Item tool : bag.items) {
                for (Class<?> inner : tool.getClass().getDeclaredClasses()) {
                    if (!TestWindow.class.isAssignableFrom(inner)) continue;
                    for (java.lang.reflect.Constructor<?> constructor : inner.getDeclaredConstructors()) {
                        Object[] arguments;
                        if (constructor.getParameterCount() == 0) arguments = new Object[0];
                        else if (constructor.getParameterCount() == 1 && constructor.getParameterTypes()[0] == tool.getClass()) arguments = new Object[]{tool};
                        else continue;
                        constructor.setAccessible(true);
                        TestWindow window = (TestWindow) constructor.newInstance(arguments);
                        require(window.camera.screenWidth() <= Game.width && window.camera.screenHeight() <= Game.height,
                                "settings panel fits " + (landscape ? "landscape: " : "portrait: ") + inner.getName());
                        if (tool instanceof MobPlacer) checkMobRegions((MobPlacer) tool, window);
                        window.destroy();
                    }
                }
            }
            checkConsumableIcons();
            scene.destroy();
        }
    }

    private static void checkConsumableIcons() throws Exception {
        TestPotion tool = new TestPotion();
        Class<?> windowType = Class.forName(TestPotion.class.getName() + "$SettingsWindow");
        java.lang.reflect.Constructor<?> constructor = windowType.getDeclaredConstructor(TestPotion.class);
        constructor.setAccessible(true);
        TestWindow window = (TestWindow) constructor.newInstance(tool);
        java.lang.reflect.Field category = TestPotion.class.getDeclaredField("cateSelected");
        category.setAccessible(true);
        java.lang.reflect.Method update = windowType.getDeclaredMethod("updateImage");
        update.setAccessible(true);
        java.lang.reflect.Method itemType = TestPotion.class.getDeclaredMethod("idToItem", int.class);
        itemType.setAccessible(true);
        java.lang.reflect.Method maxIndex = TestPotion.class.getDeclaredMethod("maxIndex", int.class);
        maxIndex.setAccessible(true);
        java.lang.reflect.Field buttons = windowType.getDeclaredField("buttonList");
        buttons.setAccessible(true);
        java.lang.reflect.Field categories = windowType.getDeclaredField("cateButtonList");
        categories.setAccessible(true);
        java.lang.reflect.Method categoryItem = TestPotion.class.getDeclaredMethod("categoryItem", int.class);
        categoryItem.setAccessible(true);
        java.util.List<?> categoryButtons = (java.util.List<?>) categories.get(window);
        for (int i = 0; i < categoryButtons.size(); i++) {
            Item representative = (Item) categoryItem.invoke(tool, i);
            requireItemPreview(((IconButton) categoryButtons.get(i)).icon(), representative);
        }
        // Start with food: these image indices overlap the unrelated main item sheet.
        for (int index : new int[]{10, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 13}) {
            category.setInt(tool, index);
            update.invoke(window);
            java.util.List<?> previews = (java.util.List<?>) buttons.get(window);
            int count = (int) maxIndex.invoke(tool, index) + 1;
            require(previews.size() == count, "category switch replaces preview buttons: " + index);
            if (index == 0 || index == 1 || index == 4 || index == 5) continue; // identity icons
            for (int i = 0; i < count; i++) {
                Item item = (Item) Reflection.newInstance((Class<?>) itemType.invoke(tool, i));
                Image preview = ((IconButton) previews.get(i)).icon();
                requireItemPreview(preview, item);
            }
        }
        window.destroy();
    }

    private static void requireItemPreview(Image preview, Item item) {
        require(preview instanceof ItemSprite, "preview uses item texture/film: " + item.getClass());
        require(preview.texture == TextureCache.get(item.texture()), "preview PNG: " + item.getClass());
        require(((ItemSprite) preview).film == item.textureFilm(), "preview film: " + item.getClass());
        RectF expected = item.textureFilm().get(item.image());
        RectF actual = preview.frame();
        require(expected.left == actual.left && expected.top == actual.top
                && expected.right == actual.right && expected.bottom == actual.bottom,
                "preview frame: " + item.getClass());
    }

    private static void checkContentLists() throws Exception {
        TestPotion tool = new TestPotion();
        java.lang.reflect.Method max = TestPotion.class.getDeclaredMethod("maxIndex", int.class);
        java.lang.reflect.Method trinket = TestPotion.class.getDeclaredMethod("idToTrinket", int.class);
        max.setAccessible(true);
        trinket.setAccessible(true);
        java.util.Set<Class<?>> available = new java.util.HashSet<>();
        int count = (int) max.invoke(tool, 13) + 1;
        for (int i = 0; i < count; i++) available.add((Class<?>) trinket.invoke(tool, i));
        require(count == available.size(), "trinket selector has no duplicates");
        require(available.size() == Catalog.TRINKETS.totalItems() + 1, "all registered trinkets plus catalyst");
        for (Class<?> type : Catalog.TRINKETS.items()) require(available.contains(type), "trinket selectable: " + type);
        require(trinket.invoke(tool, 0) == com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst.class,
                "legacy catalyst selection preserved");
        require(trinket.invoke(tool, 16) == com.shatteredpixel.shatteredpixeldungeon.items.trinkets.FerretTuft.class,
                "legacy trinket indices preserved");

        java.lang.reflect.Method mobs = MobPlacer.class.getDeclaredMethod("mobList", int.class);
        mobs.setAccessible(true);
        Class<?>[] localTypes = {
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.RatKingBoss.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mandrake.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PrisonWarden.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Treants.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.MushMen.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.ArmedSkeleton.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Chomper.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PlantMonster.Firebloom.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PlantMonster.Sorrowmoss.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PlantMonster.Icecap.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PlantMonster.Stormvine.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PlantMonster.Blindweed.class,
                com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.VaultSkeleton.class};
        int[] expected = {1, 2, 2, 3, 4, 5, 5, 6, 6, 6, 6, 6, 8};
        for (int i = 0; i < localTypes.length; i++) {
            require(((java.util.List<?>) mobs.invoke(null, expected[i])).contains(localTypes[i]),
                    "mob belongs to appearance region: " + localTypes[i]);
        }
        java.util.Set<Class<?>> regional = new java.util.HashSet<>();
        for (int i = 1; i <= 5; i++) for (Object type : (java.util.List<?>) mobs.invoke(null, i)) regional.add((Class<?>) type);
        for (Class<?> type : com.shatteredpixel.shatteredpixeldungeon.journal.Bestiary.REGIONAL.entities()) {
            require(regional.contains(type), "regional bestiary mob selectable: " + type);
        }
        MobPlacer placer = new MobPlacer();
        require(!placer.actions(Dungeon.hero).contains("LOCAL_MOBS"), "no separate local mob menu");
        Bundle legacy = new Bundle();
        legacy.put("mobTier", 2);
        legacy.put("mobIndex", 9);
        placer.restoreFromBundle(legacy);
        java.lang.reflect.Method selected = MobPlacer.class.getDeclaredMethod("selectedMobType");
        selected.setAccessible(true);
        require(selected.invoke(placer) == com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental.NewbornFireElemental.class,
                "legacy regional selection preserved");
        Bundle saved = new Bundle();
        placer.storeInBundle(saved);
        saved.put("mobTier", 1);
        saved.put("mobIndex", 0);
        MobPlacer restored = new MobPlacer();
        restored.restoreFromBundle(saved);
        require(selected.invoke(restored) == selected.invoke(placer), "new saves restore selection by mob class");
    }

    private static void checkMobRegions(MobPlacer tool, TestWindow window) throws Exception {
        java.lang.reflect.Method change = window.getClass().getDeclaredMethod("changeRegion", int.class);
        change.setAccessible(true);
        java.lang.reflect.Field buttons = window.getClass().getDeclaredField("mobButtons");
        buttons.setAccessible(true);
        java.lang.reflect.Field tier = MobPlacer.class.getDeclaredField("mobTier");
        tier.setAccessible(true);
        java.lang.reflect.Method mobs = MobPlacer.class.getDeclaredMethod("mobList", int.class);
        mobs.setAccessible(true);
        int initialTier = tier.getInt(tool);
        for (int i = 0; i < 8; i++) {
            int region = tier.getInt(tool);
            require(!Messages.get(MobPlacer.class, "region_" + region).contains(Messages.NO_TEXT_FOUND), "region label: " + region);
            java.util.List<?> previews = (java.util.List<?>) buttons.get(window);
            require(previews.size() == ((java.util.List<?>) mobs.invoke(null, region)).size(), "all regional sprites shown: " + region);
            for (Object entry : previews) {
                IconButton button = (IconButton) entry;
                require(button.left() >= 0 && button.right() <= 140, "regional sprite within window: " + region);
            }
            require(window.camera.screenWidth() <= Game.width && window.camera.screenHeight() <= Game.height,
                    "regional window fits screen: " + region);
            change.invoke(window, 1);
        }
        require(tier.getInt(tool) == initialTier, "region navigation wraps");
    }

    private static void checkEffects() {
        Rat target = new Rat();
        int health = target.HP;
        Buff.affect(target, ImmortalShieldAffecter.ImmortalShield.class);
        target.damage(100, TestModeSmoke.class);
        require(target.HP == health, "immortal shield blocks lethal damage");
        Buff.detach(target, ImmortalShieldAffecter.ImmortalShield.class);
        AttributeModifier modifier = Buff.affect(target, AttributeModifier.class);
        modifier.setAll(new float[]{2, 3, 4, 5, 0, 2}, new float[]{1, 2, 3, 4, 0, 0});
        require(target.HT == health * 2 && target.HP == health * 2, "HP multiplier preserves health ratio");
        require(modifier.affectAtk(10) == 21 && modifier.affectDef(10) == 32, "attack and armor modifiers");
        require(modifier.affectAcc(10) == 43 && modifier.affectEva(10) == 54, "accuracy and evasion modifiers");
        target.damage(10, TestModeSmoke.class);
        require(target.HP == health * 2, "incoming damage multiplier applied by combat hook");
        Buff.detach(target, AttributeModifier.class);
        require(target.HT == health && target.HP == health, "cancel restores HP baseline");
        Dungeon.hero.setLevelForTesting(30);
        require(Dungeon.hero.lvl == 30 && Dungeon.hero.exp == 0, "level control updates hero");
        Dungeon.hero.setLevelForTesting(1);
        require(Dungeon.hero.lvl == 1, "level control supports lowering level");
        require(LevelTeleporter.validDestination(18, 1), "vault branch supported");
        require(!LevelTeleporter.validDestination(15, 1) && !LevelTeleporter.validDestination(20, 1), "side branch boundaries");
        require(!LevelTeleporter.validDestination(0, 0) && !LevelTeleporter.validDestination(27, 0), "main dungeon boundaries");
        Actor.clear();
    }
}
