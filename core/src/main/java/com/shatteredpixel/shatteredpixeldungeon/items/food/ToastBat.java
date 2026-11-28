package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.FedBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Healing;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Levitation;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SaltCube;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.FoodSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.ActionIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.HeroIcon;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class ToastBat extends Food{

    {
        image = FoodSpriteSheet.TOASTBAT;
        energy = Hunger.HUNGRY/2f;
    }

    @Override
    public int value() {
        return 5 * quantity;
    }

    @Override
    public void effect(Hero hero, boolean fakeEating) {
        GLog.i( Messages.get(ToastBat.class, "effect") );
        Buff.affect(hero, ToastBatBuff.class).reset();
    }

    public static class ToastBatBuff extends FedBuff implements ActionIndicator.Action {
        {
            DURATION = 150f;
        }

        public void reset() {
            left = (int) DURATION;
        }

        @Override
        public int true_icon(boolean visible) {
            if (visible) {
                return BuffIndicator.TOASTBAT;
            } else {
                return BuffIndicator.NONE;
            }
        }

        @Override
        public boolean act() {
            left --;
            ActionIndicator.setAction(this);
            BuffIndicator.refreshHero();
            if (left < 0) {
                detach();
                return true;
            }

            //salt cube does slow this buff down, but doesn't lessen the bonus health
            spend(TICK / SaltCube.hungerGainMultiplier());
            return true;
        }

        @Override
        public void detach() {
            ActionIndicator.clearAction();

            super.detach();
        }

        @Override
        public String actionName() {
            if (target.buff(Levitation.class)!=null) {
                return Messages.get(this, "load");
            } else {
                return Messages.get(this, "fly");
            }
        }

        @Override
        public int actionIcon() {
            return HeroIcon.NIGHTWING;
        }

        @Override
        public int indicatorColor() {
            return 0x999999;
        }

        @Override
        public void doAction() {
            Levitation levitation = target.buff(Levitation.class);
            if (levitation!=null) {
                levitation.detach();
            } else {
                Buff.affect(target, Levitation.class, 8f);
            }
        }
    }

    public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

        {
            inputs =  new Class[]{BatBody.class};
            inQuantity = new int[]{1};

            cost = 3;

            output = ToastBat.class;
            outQuantity = 1;
        }

        @Override
        public boolean testIngredients(ArrayList<Item> ingredients){
            if (Dungeon.hero.pointsInTalent(Talent.MORE_RECIPE)<1) return false;

            return super.testIngredients(ingredients);
        }

    }
}
