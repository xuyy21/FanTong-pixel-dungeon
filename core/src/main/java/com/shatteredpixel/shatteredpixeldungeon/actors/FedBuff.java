package com.shatteredpixel.shatteredpixeldungeon.actors;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SaltCube;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.watabou.utils.Bundle;

public class FedBuff extends Buff {
    {
        type = buffType.POSITIVE;
        announced = true;
    }

    public int left;
    public float DURATION;

    @Override
    public boolean act() {
        left --;
        if (left < 0) {
            detach();
            if (target instanceof Hero) {
                ((Hero) target).resting = false;
            }
            return true;
        }

        //salt cube does slow this buff down, but doesn't lessen the bonus health
        spend(TICK / SaltCube.hungerGainMultiplier());
        return true;
    }

    @Override
    public boolean attachTo( Char target ) {
        //同时只能有一个食物特效
        for (FedBuff b: target.buffs(FedBuff.class).toArray(new FedBuff[0])) {
            b.detach();
        }
        return super.attachTo(target);
    }

    public void extend( float duration ) {
        left += duration;
    }

    public void reset() {
        left = (int) DURATION;
    }

    // whether show hunger buff is according to setting
    @Override
    public int icon() {
        return true_icon(PixelScene.hungerUI<2);
    }

    public int true_icon(boolean visible) {
        if (visible) {
            return BuffIndicator.WELL_FED;
        } else {
            return BuffIndicator.NONE;
        }
    }

    @Override
    public String iconTextDisplay() {
        int visualLeft = (int)(left / SaltCube.hungerGainMultiplier());
        return Integer.toString(visualLeft+1);
    }

    @Override
    public float iconFadePercent() {
        return Math.max(0, (DURATION - left) / DURATION);
    }

    @Override
    public String desc() {
        int visualLeft = (int)(left / SaltCube.hungerGainMultiplier());
        return Messages.get(this, "desc", visualLeft + 1);
    }

    private static final String LEFT = "left";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(LEFT, left);
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        left = bundle.getInt(LEFT);
    }
}
