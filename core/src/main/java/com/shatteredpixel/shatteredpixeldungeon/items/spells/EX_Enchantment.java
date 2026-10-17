package com.shatteredpixel.shatteredpixeldungeon.items.spells;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.Enchanting;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.GoldenKing;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.LivingVines;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.Magic_Rolling;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.Magic_Steps;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.WaterMoon;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Affection;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.AntiMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Brimstone;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Camouflage;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Entanglement;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Flow;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Obfuscation;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Potential;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Repulsion;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Stone;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Swiftness;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Thorns;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.MetalShard;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.Destiny;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.FortuneBloom;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.RockGuarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.TriElement;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.YinYang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blazing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blooming;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Chilling;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Corrupting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Elastic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Kinetic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Lucky;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Projecting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Unstable;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Vampiric;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndReplaceEffect;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Callback;

import java.util.ArrayList;

public class EX_Enchantment extends InventorySpell{
    {
        image = ItemSpriteSheet.EX_ENCHANTMENT;
    }

    @Override
    protected boolean usableOnItem(Item item) {
        if (item==null || !item.isIdentified() || item.cursed) {
            return false;
        }

        return !choices(item).isEmpty();
    }

    @Override
    public String desc() {
        return super.desc() + "\n\n" + Messages.get(this, "list");
    }

    private static ItemSprite.Glowing WHITE = new ItemSprite.Glowing( 0xFFFFFF );

    @Override
    public ItemSprite.Glowing glowing() {
        return WHITE;
    }

    @Override
    protected void onItemSelected(Item item) {
        ArrayList<Choice> choices = choices(item);
        if (choices.isEmpty()) {
            GLog.w(Messages.get(this, "no_effect"));
            new EX_Enchantment().collect();
            return;
        }
        Hero user = curUser;
        if (choices.size() == 1) {
            addEffect(item, choices.get(0), user);
        } else {
            String[] names = new String[choices.size()];
            String[] descriptions = new String[choices.size()];
            for (int i = 0; i < choices.size(); i++) {
                Choice choice = choices.get(i);
                names[i] = choice.sourceName + " → " + choice.name();
                descriptions[i] = choice.desc();
            }
            WndReplaceEffect.choose(item, Messages.get(this, "choose"), names, descriptions,
                    index -> addEffect(item, choices.get(index), user));
        }
    }

    private void addEffect(Item item, Choice choice, Hero user) {
        Callback onApplied = () -> {
            Sample.INSTANCE.play(Assets.Sounds.READ);
            Enchanting.show(user, item);
            updateQuickslot();
        };
        if (item instanceof Weapon) ((Weapon) item).enchant((Weapon.Enchantment) choice.effect, 3, onApplied);
        else ((Armor) item).inscribe((Armor.Glyph) choice.effect, 3, onApplied);
    }

    private ArrayList<Choice> choices(Item item) {
        ArrayList<Choice> choices = new ArrayList<>();
        if (item instanceof Weapon) {
            Weapon weapon = (Weapon) item;
            for (Weapon.Enchantment source : weapon.enchantments) {
                Weapon.Enchantment extra = matchingEnchantment(source);
                if (extra != null && weapon.getEnchantment(extra.getClass()) == null) {
                    choices.add(new Choice(extra, source.name()));
                }
            }
        } else if (item instanceof Armor) {
            Armor armor = (Armor) item;
            for (Armor.Glyph source : armor.glyphs) {
                Armor.Glyph extra = matchingGlyph(source);
                if (extra != null && armor.getGlyph(extra.getClass()) == null) {
                    choices.add(new Choice(extra, source.name()));
                }
            }
        }
        return choices;
    }

    private Weapon.Enchantment matchingEnchantment(Weapon.Enchantment ench) {
        if (ench instanceof Blazing || ench instanceof Chilling || ench instanceof Shocking) return new TriElement();
        if (ench instanceof Unstable || ench instanceof Grim || ench instanceof Vampiric) return new Destiny();
        if (ench instanceof Blooming || ench instanceof Lucky || ench instanceof Corrupting) return new FortuneBloom();
        if (ench instanceof Blocking || ench instanceof Kinetic) return new RockGuarding();
        if (ench instanceof Elastic || ench instanceof Projecting) return new YinYang();
        return null;
    }

    private Armor.Glyph matchingGlyph(Armor.Glyph glyph) {
        if (glyph instanceof Swiftness || glyph instanceof Obfuscation) return new Magic_Steps();
        if (glyph instanceof Potential || glyph instanceof Repulsion || glyph instanceof Stone) return new GoldenKing();
        if (glyph instanceof AntiMagic || glyph instanceof Brimstone || glyph instanceof Viscosity) return new Magic_Rolling();
        if (glyph instanceof Flow || glyph instanceof Affection) return new WaterMoon();
        if (glyph instanceof Camouflage || glyph instanceof Entanglement || glyph instanceof Thorns) return new LivingVines();
        return null;
    }

    private static class Choice {
        final Bundlable effect;
        final String sourceName;

        Choice(Bundlable effect, String sourceName) {
            this.effect = effect;
            this.sourceName = sourceName;
        }

        String name() {
            return effect instanceof Weapon.Enchantment ? ((Weapon.Enchantment) effect).name() : ((Armor.Glyph) effect).name();
        }

        String desc() {
            return effect instanceof Weapon.Enchantment ? ((Weapon.Enchantment) effect).desc() : ((Armor.Glyph) effect).desc();
        }
    }

    public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {
        {
            inputs = new Class[]{ScrollOfUpgrade.class, ScrollOfTransmutation.class, MetalShard.class};
            inQuantity = new int[]{1, 1, 1};

            cost = 12;

            output = EX_Enchantment.class;
            outQuantity = 1;
        }

        @Override
        public Item brew(ArrayList<Item> ingredients) {
            Catalog.countUse(MetalShard.class);
            return super.brew(ingredients);
        }
    }
}
