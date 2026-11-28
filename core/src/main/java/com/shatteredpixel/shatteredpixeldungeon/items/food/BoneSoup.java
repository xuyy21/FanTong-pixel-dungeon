package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.FedBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.MysteryBone;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.FoodSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.util.ArrayList;

public class BoneSoup extends Food{

    {
        image = FoodSpriteSheet.BONESOUP;
        energy = Hunger.HUNGRY/2f;
        canFakeEat = true;
    }

    @Override
    public int value() {
        return 8 * quantity;
    }

    @Override
    public void effect(Hero hero, boolean fakeEating){
        GLog.i( Messages.get(BoneSoup.class, "effect") );
        Buff.affect(hero, BoneSoupBuff.class).reset();
    }

    public static class BoneSoupBuff extends FedBuff {
        {
            DURATION = 150f;
        }

        public void reset() {
            left = (int) DURATION;
        }

        @Override
        public int true_icon(boolean visible) {
            if (visible) {
                return BuffIndicator.BONESOUP;
            } else {
                return BuffIndicator.NONE;
            }
        }
    }

    public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe {

        @Override
        public boolean testIngredients(ArrayList<Item> ingredients) {
            boolean meat = false;
            boolean bone = false;

            for (Item ingredient : ingredients){
                if (ingredient.quantity() > 0) {
                    if (ingredient instanceof MysteryBone) {
                        bone = true;
                    } else if (ingredient instanceof MysteryMeat
                            || ingredient instanceof StewedMeat
                            || ingredient instanceof ChargrilledMeat
                            || ingredient instanceof FrozenCarpaccio) {
                        meat = true;
                    }
                }
            }

            return meat && bone && (Dungeon.hero.pointsInTalent(Talent.MORE_RECIPE)>=2);
        }

        @Override
        public int cost(ArrayList<Item> ingredients) {
            return 3;
        }

        @Override
        public Item brew(ArrayList<Item> ingredients) {
            if (!testIngredients(ingredients)) return null;

            for (Item ingredient : ingredients){
                ingredient.quantity(ingredient.quantity() - 1);
            }

            return sampleOutput(null);
        }

        @Override
        public Item sampleOutput(ArrayList<Item> ingredients) {
            return new BoneSoup();
        }
    }
}
