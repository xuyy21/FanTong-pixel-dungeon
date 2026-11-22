package com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Electricity;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.YogFist;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class TriElement extends Weapon.Enchantment{

    private static ItemSprite.Glowing TriMix = new ItemSprite.Glowing( 0xBD75FF );


    @Override
    public int proc(Weapon weapon, Char attacker, Char defender, int damage) {
        int level = Math.max( 0, weapon.buffedLvl() );

        float procChance = procChanceMultiplier(attacker);

        int dmg = Random.NormalIntRange(2+level, 4+2*level);
        dmg = Math.round(dmg * weapon.DLY * procChance);

        if (defender instanceof Elemental.FireElemental) {
            defender.damage( Math.max(dmg, Random.NormalIntRange( defender.HT/2, defender.HT * 3/5 )), new Chill() );
        } else if (defender instanceof Elemental.FrostElemental) {
            defender.damage( Math.max(dmg, Random.NormalIntRange( defender.HT/2, defender.HT * 3/5 )), new Burning() );
        } else if (defender instanceof YogFist.SoiledFist) {
            defender.damage(dmg, new Burning());
        } else {
            List<Float> resistances =
                    Arrays.asList(defender.resist(Burning.class), defender.resist(Chill.class), defender.resist(Electricity.class));
            switch (resistances.indexOf(Collections.max(resistances))) {
                default: case 0:
                    defender.damage(dmg, Burning.class);
                    break;
                case 1:
                    defender.damage(dmg, Chill.class);
                case 2:
                    defender.damage(dmg, Electricity.class);
            }
        }

        return damage;
    }

    @Override
    public ItemSprite.Glowing glowing() {
        return TriMix;
    }
}
