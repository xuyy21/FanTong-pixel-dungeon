package com.shatteredpixel.shatteredpixeldungeon.runes.spells;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SparkParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.implement.Implement;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MissileSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.Image;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;

public class HolyLance extends TargetedSpell{
    public static HolyLance INSTANCE = new HolyLance();

    {
        type = TYPE.HOLY;
        icon = HOLY_LANCE;
        tier = 3;
    }

    @Override
    public String desc() {
        int min = 30;
        int max = 55;
        String desc =  Messages.get(this, "desc", min, max) + "\n\n" + Type() + Messages.get(this, "overrunes", (int)overRunes(Dungeon.hero));
        if (levelPunishment()>1f) desc += Messages.get(this, "level_punishment");
        desc += Messages.get(this, "runes", getRunes());
        return desc;
    }

    @Override
    public boolean canCast(Implement implement, Hero hero){
        return super.canCast(implement, hero) && hero.buff(LanceCooldown.class)==null;
    }

    @Override
    protected void onTargetSelected(Implement implement, Hero hero, Integer target){
        if (target == null){
            return;
        }

        Ballistica aim = new Ballistica(hero.pos, target, targetingFlags());

        if (Actor.findChar( aim.collisionPos ) == hero){
            GLog.i( Messages.get(Wand.class, "self_target") );
            return;
        }

        if (Actor.findChar(aim.collisionPos) != null) {
            QuickSlotButton.target(Actor.findChar(aim.collisionPos));
        } else {
            QuickSlotButton.target(Actor.findChar(target));
        }

        hero.sprite.zap( target );
        hero.busy();

        Sample.INSTANCE.play(Assets.Sounds.ZAP);

        Char enemy = Actor.findChar(aim.collisionPos);
        if (enemy != null) {
            ((MissileSprite) hero.sprite.parent.recycle(MissileSprite.class)).
                    reset(hero.sprite,
                            enemy.sprite,
                            new HolyLanceVFX(),
                            new Callback() {
                                @Override
                                public void call() {
                                    int min = Math.round(30*implement.powerMultiplier(hero, HolyLance.this));
                                    int max = Math.round(55*implement.powerMultiplier(hero, HolyLance.this));
                                    if (Char.hasProp(enemy, Char.Property.UNDEAD) || Char.hasProp(enemy, Char.Property.DEMONIC)){
                                        min = max;
                                    }
                                    enemy.damage(Random.NormalIntRange(min, max), HolyLance.this);
                                    Sample.INSTANCE.play( Assets.Sounds.HIT_MAGIC, 1, Random.Float(0.8f, 1f) );
                                    Sample.INSTANCE.play( Assets.Sounds.HIT_STAB, 1, Random.Float(0.8f, 1f) );

                                    enemy.sprite.burst(0xFFFFFFFF, 10);
                                    hero.spendAndNext(implement.delay(hero, HolyLance.this));
                                    onSpellCast(implement, hero);
                                    FlavourBuff.affect(hero, LanceCooldown.class, 30f);
                                }
                            });
        } else {
            ((MissileSprite) hero.sprite.parent.recycle(MissileSprite.class)).
                    reset(hero.sprite,
                            target,
                            new HolyLanceVFX(),
                            new Callback() {
                                @Override
                                public void call() {
                                    Splash.at(target, 0xFFFFFFFF, 10);
                                    Dungeon.level.pressCell(aim.collisionPos);
                                    hero.spendAndNext(implement.delay(hero, HolyLance.this));
                                    onSpellCast(implement, hero);
                                    FlavourBuff.affect(hero, LanceCooldown.class, 30f);
                                }
                            });
        }
    }

    public static class HolyLanceVFX extends Item {

        @Override
        public float throwAngularSpeed() {
            return 0f;
        }

        {
            image = ItemSpriteSheet.THROWING_SPIKE;
        }

        @Override
        public ItemSprite.Glowing glowing() {
            return new ItemSprite.Glowing(0xFFFFFF, 0.1f);
        }

        @Override
        public Emitter emitter() {
            Emitter emitter = new Emitter();
            emitter.pos( 5, 5, 0, 0);
            emitter.fillTarget = false;
            emitter.pour(SparkParticle.FACTORY, 0.025f);
            return emitter;
        }
    }

    public static class LanceCooldown extends FlavourBuff {

        @Override
        public int icon() {
            return BuffIndicator.TIME;
        }

        @Override
        public void tintIcon(Image icon) {
            icon.hardlight(0.67f, 0.67f, 0);
        }

        public float iconFadePercent() { return Math.max(0, visualcooldown() / 30); }
    }
}
