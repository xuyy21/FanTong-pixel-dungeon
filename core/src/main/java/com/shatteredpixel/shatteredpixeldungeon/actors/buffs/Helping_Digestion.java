package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.actors.FedBuff;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

public class Helping_Digestion extends FedBuff {

    {
        DURATION = 100f;
    }

    @Override
    public int true_icon(boolean visible) {
        if (visible) {
            return BuffIndicator.WELL_FED;
        } else {
            return BuffIndicator.NONE;
        }
    }
}
