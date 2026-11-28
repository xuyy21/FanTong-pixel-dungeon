package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.actors.FedBuff;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;

public class RabbitMagic extends FedBuff {

    {
        DURATION = 20f;
    }

    @Override
    public int true_icon(boolean visible) {
        if (visible) {
            return BuffIndicator.RABBIT_MAGIC;
        } else {
            return BuffIndicator.NONE;
        }
    }
}
