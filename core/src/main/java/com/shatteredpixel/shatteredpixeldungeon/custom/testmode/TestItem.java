/* SPDX-License-Identifier: GPL-3.0-or-later
 * Adapted from showerrr/statistical-shattered-pixel-dungeon, commit 04155450f8bd4cd3b6b3988fea41b344b6855c73.
 * See docs/test-mode-tools.md for provenance and local adaptations.
 */
package com.shatteredpixel.shatteredpixeldungeon.custom.testmode;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.watabou.utils.Bundle;

public class TestItem extends Item {
    {
        unique = true;
        bones = false;
    }

    protected boolean changeDefAct = false;

    protected void changeDefaultAction(String action){
        if(!allowChange(action)) return;
        defaultAction = action;
    }

    protected boolean allowChange(String action){
        return !(action.equals(AC_DROP) || action.equals(AC_THROW));
    }

    @Override
    public void execute(Hero hero, String action){
        super.execute(hero, action);
        if(changeDefAct) changeDefaultAction(action);
    }

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        if (defaultAction != null) bundle.put("test_default_action", defaultAction);
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        if (bundle.contains("test_default_action")) defaultAction = bundle.getString("test_default_action");
    }

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean isIdentified() {
        return true;
    }
}
