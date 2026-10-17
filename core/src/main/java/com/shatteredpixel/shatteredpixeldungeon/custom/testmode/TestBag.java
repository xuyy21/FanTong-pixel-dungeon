/* SPDX-License-Identifier: GPL-3.0-or-later
 * Adapted from showerrr/statistical-shattered-pixel-dungeon, commit 04155450f8bd4cd3b6b3988fea41b344b6855c73.
 * See docs/test-mode-tools.md for provenance and local adaptations.
 */
package com.shatteredpixel.shatteredpixeldungeon.custom.testmode;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.custom.testmode.generator.*;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;

public class TestBag extends Bag {
    {
        image = ItemSpriteSheet.LOCKED_CHEST;
    }

    @Override
    public boolean canHold( Item item ) {
        if (item instanceof TestItem || item instanceof CustomWeapon
                || item instanceof WandOfReflectDisintegration || item instanceof WandOfScanningBeam){
            return super.canHold(item);
        } else {
            return false;
        }
    }

    @Override
    public int value() {
        return 0;
    }

    public int capacity(){
        return 30;
    }

    // Populate only on a new test run; bundle restoration must not duplicate tools.
    public static void giveTo(Hero hero) {
        TestBag bag = new TestBag();
        bag.collect(hero.belongings.backpack);
        Item[] tools = {
                new MobPlacer(), new TrapPlacer(), new TerrainPlacer(), new BlobsEmitter(),
                new MobAttributeViewer(), new EnemyAttributeModifier(), new ImmortalShieldAffecter(),
                new LevelTeleporter(), new TimeReverser(), new BackpackCleaner(), new StrengthSetting(),
                new TestArmor(), new TestArtifact(), new TestMelee(), new TestMissile(),
                new TestRing(), new TestPotion(), new TestMisc(), new LazyTest(),
                new CustomWeapon(), new WandOfReflectDisintegration(), new WandOfScanningBeam()
        };
        for (Item tool : tools) tool.identify().collect(bag);
    }
}
