package com.shatteredpixel.shatteredpixeldungeon.runes;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;

import java.util.ArrayList;
import java.util.Arrays;

public class RunicAsh extends Item {
    {
        image = ItemSpriteSheet.RUNICASH;
        stackable = true;
    }

    @Override
    public boolean isUpgradable() {
        return false;
    }

    @Override
    public boolean isIdentified() {
        return true;
    }

    @Override
    public int energyVal(){
        return 2*quantity;
    }

    public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe{
        @Override
        public boolean testIngredients(ArrayList<Item> ingredients){
            for (Item i : ingredients) {
                if (!(i instanceof MeleeWeapon || i instanceof Armor || i instanceof Ring) || i.isEquipped(Dungeon.hero) || !i.cursedKnown || i.cursed)
                    return false;
            }

            return !ingredients.isEmpty();
        }

        @Override
        public int cost(ArrayList<Item> ingredients) {
            return 0;
        }

        @Override
        public Item brew(ArrayList<Item> ingredients) {
            Item result = sampleOutput(ingredients);

            for (Item i : ingredients){
                if (!i.isIdentified()) {
                    result.quantity(result.quantity() + i.level());
                }
                i.quantity(0);
                if (i.isEquipped(Dungeon.hero))
                    ((EquipableItem) i).doUnequip(Dungeon.hero, false);
            }

            return result;
        }

        @Override
        public Item sampleOutput(ArrayList<Item> ingredients){
            int ashQuantity = 0;

            for (Item i : ingredients) {
                ashQuantity++;
                if (i.isIdentified()){
                    ashQuantity += 2 * i.level();
                }

                if (i instanceof MeleeWeapon) {
                    for (Weapon.Enchantment effect : ((MeleeWeapon) i).enchantments) {
                        if (!effect.curse()) {
                            ashQuantity += Arrays.asList(Weapon.Enchantment.ex).contains(effect.getClass()) ? 3 : 1;
                        }
                    }
                }

                if (i instanceof Armor) {
                    for (Armor.Glyph effect : ((Armor) i).glyphs) {
                        if (!effect.curse()) {
                            ashQuantity += Arrays.asList(Armor.Glyph.ex).contains(effect.getClass()) ? 3 : 1;
                        }
                    }
                }
            }

            return new RunicAsh().quantity(ashQuantity);
        }
    }
}
