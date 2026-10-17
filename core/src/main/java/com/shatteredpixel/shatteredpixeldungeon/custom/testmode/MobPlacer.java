/* SPDX-License-Identifier: GPL-3.0-or-later
 * Adapted from showerrr/statistical-shattered-pixel-dungeon, commit 04155450f8bd4cd3b6b3988fea41b344b6855c73.
 * See docs/test-mode-tools.md for provenance and local adaptations.
 */
package com.shatteredpixel.shatteredpixeldungeon.custom.testmode;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.*;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.VaultLaser;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.VaultSentry;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.quest.vault.*;
import com.shatteredpixel.shatteredpixeldungeon.custom.messages.M;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.PrisonBossLevel_Warden;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerBossLevel_Rat;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.StatueSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MobPlacer extends TestItem {
    private static final String AC_PLACE = "place";
    private static final String AC_SET = "set";
    private int mobTier = 1;
    private int mobIndex = 0;
    private int elite_op = 0;

    { image = ItemSpriteSheet.CANDLE; defaultAction = AC_PLACE; }

    private static final List<Class<? extends ChampionEnemy>> eliteBuffs = Arrays.asList(
            ChampionEnemy.Blazing.class, ChampionEnemy.AntiMagic.class, ChampionEnemy.Blessed.class,
            ChampionEnemy.Giant.class, ChampionEnemy.Growing.class, ChampionEnemy.Projecting.class);

    // The first seven groups preserve the original selector's indices. Local mobs belong
    // to their actual region (MobSpawner / Bestiary), rather than a separate local menu.
    private enum Region {
        SEWERS(Rat.class, Gnoll.class, GnollExile.class, Snake.class, Albino.class, Crab.class,
                HermitCrab.class, Swarm.class, Slime.class, CausticSlime.class, FetidRat.class,
                GnollTrickster.class, GreatCrab.class, RatKingBoss.class),
        PRISON(Skeleton.class, Thief.class, Bandit.class, DM100.class, Guard.class,
                Necromancer.class, SpectralNecromancer.class, RotLasher.class, RotHeart.class,
                Elemental.NewbornFireElemental.class, Mandrake.class, PrisonWarden.class),
        CAVES(Bat.class, Brute.class, ArmoredBrute.class, Shaman.RedShaman.class, Spinner.class,
                DM200.class, DM201.class, Treants.class, Shaman.BlueShaman.class, Shaman.PurpleShaman.class),
        CITY(Ghoul.class, Warlock.class, Monk.class, Senior.class, Golem.class,
                Elemental.FireElemental.class, Elemental.FrostElemental.class,
                Elemental.ShockElemental.class, Elemental.ChaosElemental.class, MushMen.class),
        HALLS(RipperDemon.class, DemonSpawner.class, Eye.class, Succubus.class, Scorpio.class,
                Acidic.class, ArmedSkeleton.class, Chomper.class),
        UNIVERSAL(Statue.class, ArmoredStatue.class, Mimic.class, GoldenMimic.class,
                CrystalMimic.class, EbonyMimic.class, Wraith.class, TormentedSpirit.class,
                Piranha.class, PhantomPiranha.class, PlantMonster.Firebloom.class,
                PlantMonster.Sorrowmoss.class, PlantMonster.Icecap.class,
                PlantMonster.Stormvine.class, PlantMonster.Blindweed.class),
        MINES(CrystalSpire.class, CrystalGuardian.class, CrystalWisp.class,
                GnollGeomancer.class, GnollGuard.class, GnollSapper.class),
        VAULT(VaultRat.class, VaultSkeleton.class, VaultDM100.class, VaultShaman.class,
                VaultDM200.class, VaultGhoul.class, VaultElemental.Fire.class,
                VaultElemental.Frost.class, VaultElemental.Shock.class, VaultGolem.class,
                VaultSentry.class, VaultLaser.class, VaultBossElemental.class);

        final List<Class<? extends Mob>> mobs;
        @SafeVarargs Region(Class<? extends Mob>... types) {
            mobs = Collections.unmodifiableList(Arrays.asList(types));
        }
    }

    private static List<Class<? extends Mob>> mobList(int tier) {
        return Region.values()[Math.max(1, Math.min(tier, Region.values().length)) - 1].mobs;
    }

    protected int maxMobIndex(int tier) { return mobList(tier).size() - 1; }

    private Class<? extends Mob> selectedMobType() { return mobList(mobTier).get(mobIndex); }

    @Override public ArrayList<String> actions(Hero hero) {
        ArrayList<String> actions = super.actions(hero);
        actions.add(AC_PLACE);
        actions.add(AC_SET);
        return actions;
    }

    private static boolean supportsLevel(Class<? extends Mob> type, Level level) {
        if (type == RatKingBoss.class) return level instanceof SewerBossLevel_Rat;
        if (type == PrisonWarden.class) return level instanceof PrisonBossLevel_Warden;
        if (type == VaultBossElemental.class) return level instanceof VaultLevel;
        return true;
    }

    @Override public void execute(Hero hero, String action) {
        super.execute(hero, action);
        if (AC_SET.equals(action)) {
            GameScene.show(new WndSetMob());
        } else if (AC_PLACE.equals(action)) {
            final Class<? extends Mob> type = selectedMobType();
            GameScene.selectCell(new CellSelector.Listener() {
                @Override public void onSelect(Integer cell) {
                    if (cell == null) return;
                    if (!canPlaceMob(cell)) { GLog.w(M.L(MobPlacer.class, "forbidden")); return; }
                    if (!supportsLevel(type, Dungeon.level)) { GLog.w(M.L(MobPlacer.class, "boss_floor")); return; }
                    try {
                        Mob mob = Reflection.newInstance(type);
                        if (mob == null) return;
                        mob.pos = cell;
                        if (mob instanceof Statue) ((Statue) mob).createWeapon(false);
                        if (mob instanceof Mimic) {
                            ((Mimic) mob).items = null;
                            ((Mimic) mob).setLevel(Dungeon.depth);
                            if (mob instanceof CrystalMimic) {
                                ((Mimic) mob).items = new ArrayList<>();
                                ((Mimic) mob).items.add(Generator.random());
                            }
                        }
                        GameScene.add(mob);
                        for (int i = 0; i < eliteBuffs.size(); i++) {
                            if ((elite_op & (1 << i)) != 0) Buff.affect(mob, eliteBuffs.get(i));
                        }
                        ScrollOfTeleportation.appear(mob, cell);
                        Dungeon.level.occupyCell(mob);
                    } catch (Exception error) { ShatteredPixelDungeon.reportException(error); }
                    hero.next();
                }
                @Override public String prompt() { return M.L(MobPlacer.class, "prompt"); }
            });
        }
    }

    private boolean canPlaceMob(int cell) {
        return Dungeon.level.insideMap(cell) && Actor.findChar(cell) == null
                && (!Dungeon.level.solid[cell] || Dungeon.level.map[cell] == Terrain.DOOR
                || Dungeon.level.map[cell] == Terrain.OPEN_DOOR);
    }

    @Override public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put("mobTier", mobTier);
        bundle.put("mobIndex", mobIndex);
        bundle.put("elite_ops", elite_op);
        bundle.put("selected_mob", selectedMobType());
    }

    @Override public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        mobTier = Math.max(1, Math.min(Region.values().length, bundle.getInt("mobTier")));
        mobIndex = Math.max(0, Math.min(maxMobIndex(mobTier), bundle.getInt("mobIndex")));
        elite_op = bundle.getInt("elite_ops") & ((1 << eliteBuffs.size()) - 1);
        if (bundle.contains("selected_mob")) {
            Class<?> selected = bundle.getClass("selected_mob");
            for (int tier = 1; tier <= Region.values().length; tier++) {
                int index = mobList(tier).indexOf(selected);
                if (index >= 0) { mobTier = tier; mobIndex = index; break; }
            }
        }
    }

    private class WndSetMob extends TestWindow {
        private static final int WIDTH = 140;
        private static final int BTN_SIZE = 18;
        private static final int GAP = 2;
        private static final int COLUMNS = (WIDTH + GAP) / (BTN_SIZE + GAP);
        private static final int GRID_TOP = 26;
        private final RenderedTextBlock selectedPage;
        private final RenderedTextBlock selectedMob;
        private final ArrayList<IconButton> mobButtons = new ArrayList<>();
        private final ArrayList<CheckBox> eliteOptions = new ArrayList<>();

        public WndSetMob() {
            RedButton previous = new RedButton("<<<", 8) {
                @Override public void onClick() { changeRegion(-1); }
            };
            previous.setRect(0, GAP, 24, 18);
            add(previous);
            RedButton next = new RedButton(">>>", 8) {
                @Override public void onClick() { changeRegion(1); }
            };
            next.setRect(WIDTH - 24, GAP, 24, 18);
            add(next);
            selectedPage = PixelScene.renderTextBlock("", 7);
            selectedPage.maxWidth(WIDTH - 52);
            add(selectedPage);
            selectedMob = PixelScene.renderTextBlock("", 9);
            selectedMob.hardlight(TITLE_COLOR);
            selectedMob.maxWidth(WIDTH);
            add(selectedMob);
            for (int i = 0; i < eliteBuffs.size(); i++) {
                CheckBox option = new CheckBox(M.L(MobPlacer.class, "elite_name" + i)) {
                    @Override protected void onClick() { super.onClick(); updateEliteSettings(); }
                };
                option.checked((elite_op & (1 << i)) != 0);
                eliteOptions.add(option);
                add(option);
            }
            refreshImage();
        }

        private void changeRegion(int direction) {
            mobTier = Math.floorMod(mobTier - 1 + direction, Region.values().length) + 1;
            mobIndex = Math.min(mobIndex, maxMobIndex(mobTier));
            refreshImage();
        }

        private void updateEliteSettings() {
            elite_op = 0;
            for (int i = 0; i < eliteOptions.size(); i++) {
                if (eliteOptions.get(i).checked()) elite_op |= 1 << i;
            }
        }

        private void updateSelectedMob() {
            selectedPage.text(M.L(MobPlacer.class, "region_" + mobTier) + " (" + mobTier + "/" + Region.values().length + ")");
            selectedMob.text(M.L(selectedMobType(), "name"));
            layout();
        }

        private void layout() {
            selectedPage.setPos((WIDTH - selectedPage.width()) / 2, 5);
            PixelScene.align(selectedPage);
            int rows = (mobButtons.size() + COLUMNS - 1) / COLUMNS;
            selectedMob.setPos((WIDTH - selectedMob.width()) / 2, GRID_TOP + rows * (BTN_SIZE + GAP) + GAP);
            float top = selectedMob.bottom() + 2 * GAP;
            for (int i = 0; i < eliteOptions.size(); i++) {
                eliteOptions.get(i).setRect((i % 2) * (WIDTH / 2f + GAP / 2f),
                        top + (i / 2) * (16 + GAP), WIDTH / 2f - GAP / 2f, 16);
            }
            resize(WIDTH, (int) eliteOptions.get(eliteOptions.size() - 1).bottom() + GAP);
        }

        private void refreshImage() {
            for (IconButton button : mobButtons) { remove(button); button.destroy(); }
            mobButtons.clear();
            List<Class<? extends Mob>> types = mobList(mobTier);
            for (int i = 0; i < types.size(); i++) {
                final int index = i;
                IconButton button = new IconButton() {
                    @Override public void onClick() { mobIndex = index; updateSelectedMob(); }
                };
                CharSprite sprite;
                if (types.get(i) == ArmoredStatue.class) {
                    sprite = new StatueSprite();
                    ((StatueSprite) sprite).setArmor(1);
                } else {
                    Mob mob = Reflection.newInstance(types.get(i));
                    sprite = mob.sprite();
                }
                float size = Math.max(sprite.width(), sprite.height());
                sprite.scale.set(BTN_SIZE / size);
                button.icon(sprite);
                button.setRect((i % COLUMNS) * (BTN_SIZE + GAP), GRID_TOP + (i / COLUMNS) * (BTN_SIZE + GAP), BTN_SIZE, BTN_SIZE);
                add(button);
                mobButtons.add(button);
            }
            updateSelectedMob();
        }

        @Override public void onBackPressed() { updateEliteSettings(); super.onBackPressed(); }
    }
}
