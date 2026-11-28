package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.FedBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Eye;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.YogDzewa;
import com.shatteredpixel.shatteredpixeldungeon.effects.Beam;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.PurpleParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SaltCube;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.FoodSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.ui.ActionIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.HeroIcon;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class EyeCake extends Food{

    {
        image = FoodSpriteSheet.EYE_CKAE;
        energy = Hunger.STARVING+Hunger.HUNGRY/2;
        canFakeEat = true;
    }

    @Override
    public int value() {
        return 25 * quantity;
    }

    @Override
    public void effect(Hero hero, boolean fakeEating){
        GLog.i( Messages.get(EyeCake.class, "effect") );
        Buff.affect(hero, EyeCakeBuff.class).reset();
    }

    public static class EyeCakeBuff extends FedBuff implements ActionIndicator.Action {
        {
            DURATION = 150f;
        }

        public void reset() {
            left = (int) DURATION;
        }

        @Override
        public int true_icon(boolean visible) {
            if (visible) {
                return BuffIndicator.EYECAKE;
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
            return Messages.get(this,"actionname");
        }

        @Override
        public int actionIcon() {
            return HeroIcon.EYE;
        }

        @Override
        public int indicatorColor() {
            return 0xAA0000;
        }

        @Override
        public void doAction() {
            GameScene.selectCell(new CellSelector.Listener() {
                @Override
                public void onSelect(Integer cell) {
                    if (cell==null) return;
                    target.sprite.turnTo(target.pos, cell);
                    Ballistica beam = new Ballistica(target.pos, cell, Ballistica.STOP_SOLID);
                    if (Actor.findChar(cell) != null){
                        target.sprite.parent.add(new Beam.DeathRay(target.sprite.center(), Actor.findChar(cell).sprite.center()));
                    } else {
                        target.sprite.parent.add(new Beam.DeathRay(target.sprite.center(), DungeonTilemap.raisedTileCenterToWorld(cell)));
                    }
                    Sample.INSTANCE.play( Assets.Sounds.RAY );
                    boolean terrainAffected = false;

                    Invisibility.dispel(target);
                    for (int pos : beam.subPath(1, beam.dist)) {

                        if (Dungeon.level.flamable[pos]) {

                            Dungeon.level.destroy( pos );
                            GameScene.updateMap( pos );
                            terrainAffected = true;

                        }

                        Char ch = Actor.findChar( pos );
                        if (ch == null) {
                            continue;
                        }

                        int dmg = Random.NormalIntRange( 30, 50 );

                        //Yog-Dzewa taking 1/5 damage
                        if (ch instanceof YogDzewa){
                            dmg *= 0.2f;
                        }

                        ch.damage( dmg, new Eye.DeathGaze() );

                        ch.sprite.flash();
                        CellEmitter.center( pos ).burst( PurpleParticle.BURST, Random.IntRange( 1, 2 ) );
                    }

                    if (terrainAffected) {
                        Dungeon.observe();
                    }

                    ((Hero)target).spendAndNext(3*Actor.TICK);
                }

                @Override
                public String prompt() {
                    return Messages.get(EyeCakeBuff.class, "select");
                }
            });
        }
    }

    public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe {

        @Override
        public boolean testIngredients(ArrayList<Item> ingredients) {
            boolean eye = false;
            boolean pasty = false;

            for (Item ingredient : ingredients){
                if (ingredient.quantity() > 0) {
                    if (ingredient.getClass() == Pasty.class) {
                        pasty = true;
                    } else if (ingredient instanceof BigEye) {
                        eye = true;
                    }
                }
            }

            return eye && pasty && (Dungeon.hero.pointsInTalent(Talent.MORE_RECIPE)>=3);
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
            return new EyeCake();
        }
    }
}
