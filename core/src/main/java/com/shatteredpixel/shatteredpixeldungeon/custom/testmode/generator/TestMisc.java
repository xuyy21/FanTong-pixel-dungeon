/* SPDX-License-Identifier: GPL-3.0-or-later
 * Adapted from showerrr/statistical-shattered-pixel-dungeon, commit 04155450f8bd4cd3b6b3988fea41b344b6855c73.
 * See docs/test-mode-tools.md for provenance and local adaptations.
 */
package com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.implement.Implement;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.runes.Runes;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTextInput;
import com.watabou.utils.Bundle;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/** Catalog-backed generator: includes local equipment, food, implements and crafting items. */
public class TestMisc extends TestGenerator {
    private static final String AC_RECIPES = "RECIPES";
    private static final String AC_RUNES = "RUNES";
    private static final String AC_RECHARGE = "RECHARGE";
    private static final int PAGE_SIZE = 6;
    private int amount = 1;
    private int upgrade = 0;
    private boolean cursed = false;

    { image = ItemSpriteSheet.CHEST; }

    private static String text(String key, Object... args) {
        return Messages.get(TestMisc.class, key, args);
    }

    @Override
    public ArrayList<String> actions(Hero hero) {
        ArrayList<String> actions = super.actions(hero);
        actions.add(AC_RECIPES);
        actions.add(AC_RUNES);
        actions.add(AC_RECHARGE);
        return actions;
    }

    @Override
    public void execute(Hero hero, String action) {
        super.execute(hero, action);
        if (AC_GIVE.equals(action)) {
            List<Catalog> catalogs = new ArrayList<>();
            for (Catalog catalog : Catalog.values()) {
                if (catalog != Catalog.ENCHANTMENTS && catalog != Catalog.GLYPHS) catalogs.add(catalog);
            }
            choose(text("name"), catalogs, Catalog::title, catalog -> {
                List<Class<? extends Item>> types = new ArrayList<>();
                for (Class<?> type : catalog.items()) {
                    if (Item.class.isAssignableFrom(type)) types.add(type.asSubclass(Item.class));
                }
                choose(catalog.title(), types, type -> Messages.get(type, "name"), type -> {
                    Item item = Reflection.newInstance(type);
                    if (item != null) configure(item);
                }, 0);
            }, 0);
        } else if (AC_RECIPES.equals(action)) {
            List<Class<? extends Item>> recipes = java.util.Arrays.asList(
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROBerryCake.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROBlackPudding.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROCookit.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROGlandcandy.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROGoldenPudding.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROHoneyMeat.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROIcecream.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROJuice.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROLarva.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROMandrake_liquor.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROMushroomSoup.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROScorpioTempura.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROSmallRation.class,
                    com.shatteredpixel.shatteredpixeldungeon.items.recipes.ROTempura.class);
            choose(text("recipes"), recipes, type -> Reflection.newInstance(type).name(),
                    type -> configure(Reflection.newInstance(type)), 0);
        } else if (AC_RUNES.equals(action)) {
            int count = Runes.RUNES_NUM * Runes.RUNES_NUM * Runes.RUNES_NUM;
            for (int i = 0; i < count; i++) {
                if (Runes.getSpell(i) == null) continue;
                Runes.setKnown(i, true);
                for (Implement implement : hero.belongings.getAllItems(Implement.class)) {
                    if (!implement.spells.contains(Runes.getSpell(i))) implement.spells.add(Runes.getSpell(i));
                }
            }
            GLog.p(text("runes_ready"));
        } else if (AC_RECHARGE.equals(action)) {
            for (Wand wand : hero.belongings.getAllItems(Wand.class)) {
                wand.curCharges = wand.maxCharges;
                wand.partialCharge = 0;
            }
            for (Artifact artifact : hero.belongings.getAllItems(Artifact.class)) artifact.charge(hero, 1000);
            for (Implement implement : hero.belongings.getAllItems(Implement.class)) implement.curCooldown = 0;
            Item.updateQuickslot();
            GLog.p(text("recharged"));
        }
    }

    // Bounded pages keep every catalog usable on small portrait screens.
    public static <T> void choose(String title, List<T> entries, Function<T, String> label,
                                   Consumer<T> selected, int page) {
        int start = page * PAGE_SIZE;
        int end = Math.min(entries.size(), start + PAGE_SIZE);
        List<String> options = new ArrayList<>();
        for (int i = start; i < end; i++) options.add(label.apply(entries.get(i)));
        int next = options.size();
        if (end < entries.size()) options.add(text("next"));
        int previous = options.size();
        if (page > 0) options.add(text("previous"));
        GameScene.show(new WndOptions(title, text("page", page + 1,
                Math.max(1, (entries.size() + PAGE_SIZE - 1) / PAGE_SIZE)), options.toArray(new String[0])) {
            @Override protected void onSelect(int index) {
                if (index < end - start) selected.accept(entries.get(start + index));
                else if (index == next && end < entries.size()) choose(title, entries, label, selected, page + 1);
                else if (index == previous && page > 0) choose(title, entries, label, selected, page - 1);
            }
        });
    }

    private void configure(Item item) {
        GameScene.show(new WndOptions(Messages.get(item, "name"),
                text("settings", amount, upgrade, cursed ? text("yes") : text("no")),
                text("create"), text("quantity"), text("level"), text("curse"), text("enchant")) {
            @Override protected void onSelect(int index) {
                switch (index) {
                    case 0:
                        if (item instanceof Artifact) {
                            ((Artifact) item).transferUpgrade(Math.min(10, upgrade));
                        } else if (item.isUpgradable()) item.level(upgrade);
                        if (item.stackable) item.quantity(amount);
                        item.cursed = cursed;
                        item.identify();
                        if (!item.collect(curUser.belongings.backpack)) {
                            // Full inventories must not silently discard generated items.
                            com.shatteredpixel.shatteredpixeldungeon.Dungeon.level.drop(item, curUser.pos).sprite.drop();
                        }
                        GLog.p(text("created", item.name()));
                        break;
                    case 1: number(item, true); break;
                    case 2: number(item, false); break;
                    case 3: cursed = !cursed; configure(item); break;
                    case 4: enchant(item); break;
                }
            }
        });
    }

    private void number(Item item, boolean quantity) {
        GameScene.show(new WndTextInput(text(quantity ? "quantity" : "level"),
                text(quantity ? "quantity_range" : "level_range"),
                String.valueOf(quantity ? amount : upgrade), 5, false, text("yes"), text("no")) {
            @Override public void onSelect(boolean positive, String value) {
                if (positive) {
                    try {
                        int parsed = Integer.parseInt(value.trim());
                        if (quantity) amount = Math.max(1, Math.min(10000, parsed));
                        else upgrade = Math.max(0, Math.min(30, parsed));
                    } catch (NumberFormatException e) { GLog.w(text("invalid_number")); }
                }
                configure(item);
            }
        });
    }

    private void enchant(Item item) {
        Catalog catalog;
        if (item instanceof Weapon) catalog = Catalog.ENCHANTMENTS;
        else if (item instanceof Armor) catalog = Catalog.GLYPHS;
        else { GLog.w(text("no_enchant")); configure(item); return; }
        List<Class<?>> types = new ArrayList<>(catalog.items());
        types.add(0, null);
        choose(catalog.title(), types, type -> type == null ? text("none") : Messages.get(type, "name", ""), type -> {
            if (item instanceof Weapon) ((Weapon) item).enchant(type == null ? null :
                    (Weapon.Enchantment) Reflection.newInstance(type));
            else ((Armor) item).inscribe(type == null ? null : (Armor.Glyph) Reflection.newInstance(type));
            configure(item);
        }, 0);
    }

    @Override public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put("amount", amount);
        bundle.put("upgrade", upgrade);
        bundle.put("cursed", cursed);
    }

    @Override public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        amount = Math.max(1, Math.min(10000, bundle.getInt("amount")));
        upgrade = Math.max(0, Math.min(30, bundle.getInt("upgrade")));
        cursed = bundle.getBoolean("cursed");
    }
}
