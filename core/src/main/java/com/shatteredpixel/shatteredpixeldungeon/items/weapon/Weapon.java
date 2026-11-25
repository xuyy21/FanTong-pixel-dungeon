/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2025 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Arrow;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Berserk;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.cleric.AscendedForm;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.ElementalStrike;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.ShadowClone;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.BodyForm;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.HolyWeapon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.Smite;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.MirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.food.AllySoup;
import com.shatteredpixel.shatteredpixeldungeon.items.food.BoneSoup;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfArcana;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.Destiny;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.FortuneBloom;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.RockGuarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.TriElement;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.EX_enchantments.YinYang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Annoying;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Dazzling;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Displacing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Explosive;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Friendly;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Polarized;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Pressurized;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Sacrificial;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Wayward;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.curses.Wondrous;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blazing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blooming;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Chilling;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Corrupting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Crystal;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Elastic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Eldritch;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Kinetic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Lucky;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Projecting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Unstable;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Vampiric;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Venomous;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Vorpal;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.MeleeWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.RunicBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Scimitar;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.messages.EffectText;
import com.shatteredpixel.shatteredpixeldungeon.runes.spells.RunicLance;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndReplaceEffect;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;

abstract public class Weapon extends KindOfWeapon {

	public float    ACC = 1f;	// Accuracy modifier
	public float	DLY	= 1f;	// Speed modifier
	public int      RCH = 1;    // Reach modifier (only applies to melee hits)

	public enum Augment {
		SPEED   (0.7f, 2/3f),
		DAMAGE  (1.5f, 5/3f),
		NONE	(1.0f, 1f);

		private float damageFactor;
		private float delayFactor;

		Augment(float dmg, float dly){
			damageFactor = dmg;
			delayFactor = dly;
		}

		public int damageFactor(int dmg){
			return Math.round(dmg * damageFactor);
		}

		public float damageFactor(float dmg){
			return dmg * damageFactor;
		}

		public float delayFactor(float dly){
			return dly * delayFactor;
		}
	}

	public Augment augment = Augment.NONE;

	protected int usesToID(){
		return 20;
	}
	protected float usesLeftToID = usesToID();
	protected float availableUsesToID = usesToID()/2f;
	
	/** Effects run in list order. enchant(...) uses a default capacity of one. */
	public final ArrayList<Enchantment> enchantments = new ArrayList<>();
	public boolean enchantHardened = false;
	public boolean curseInfusionBonus = false;
	public boolean masteryPotionBonus = false;

	@Override
	public int proc( Char attacker, Char defender, int damage ) {

		if (attacker.buff(MagicImmune.class) == null) {
			Enchantment trinityEnchant = null;
            //only when it's the hero or a char that uses the hero's weapon
            if (Dungeon.hero.buff(BodyForm.BodyFormBuff.class) != null && this instanceof MeleeWeapon
                    && (attacker == Dungeon.hero || attacker instanceof MirrorImage || attacker instanceof ShadowClone.ShadowAlly)){
				trinityEnchant = Dungeon.hero.buff(BodyForm.BodyFormBuff.class).enchant();
				if (trinityEnchant != null && getEnchantment(trinityEnchant.getClass()) != null){
					trinityEnchant = null;
				}
			}

			if (attacker instanceof Hero && isEquipped((Hero) attacker)
					&& attacker.buff(HolyWeapon.HolyWepBuff.class) != null){
				damage = procEnchantments(this, attacker, defender, damage,
						((Hero) attacker).subClass != HeroSubClass.PALADIN);
				if (defender.isAlive() && trinityEnchant != null){
					damage = trinityEnchant.proc(this, attacker, defender, damage);
				}
				if (defender.isAlive()) {
					int dmg = ((Hero) attacker).subClass == HeroSubClass.PALADIN ? 6 : 2;
					defender.damage(Math.round(dmg * Enchantment.genericProcChanceMultiplier(attacker)), HolyWeapon.INSTANCE);
				}

			} else {
				damage = procEnchantments(this, attacker, defender, damage, false);

				if (defender.isAlive() && trinityEnchant != null){
					damage = trinityEnchant.proc(this, attacker, defender, damage);
				}
			}

			if (attacker instanceof Hero && isEquipped((Hero) attacker) &&
					attacker.buff(Smite.SmiteTracker.class) != null && defender.isAlive()){
				defender.damage(Smite.bonusDmg((Hero) attacker, defender), Smite.INSTANCE);
			}
		}

        //do not progress toward ID in the specific case of a missile weapon with no parent using
        // up it's last shot, as in this case there's nothing left to ID anyway
        if (this instanceof MissileWeapon
                && ((MissileWeapon) this).durabilityLeft() <= ((MissileWeapon) this).durabilityPerUse()
                && ((MissileWeapon) this).parent == null){
            return damage;
        }

		if (!levelKnown && attacker == Dungeon.hero) {
			float uses = Math.min( availableUsesToID, Talent.itemIDSpeedFactor(Dungeon.hero, this) );
			availableUsesToID -= uses;
			usesLeftToID -= uses;
			if (usesLeftToID <= 0) {
				if (ShardOfOblivion.passiveIDDisabled()){
					if (usesLeftToID > -1){
						GLog.p(Messages.get(ShardOfOblivion.class, "identify_ready"), name());
					}
					setIDReady();
				} else {
					identify();
					GLog.p(Messages.get(Weapon.class, "identify"));
					Badges.validateItemLevelAquired(this);
				}
			}
		}

		return damage;
	}

	/** Process only the stored enchantments, without identification or holy bonus damage. */
	public int procEnchantments(Weapon procWeapon, Char attacker, Char defender, int damage, boolean cursesOnly) {
		if (attacker.buff(MagicImmune.class) != null) return damage;
		Enchantment.ProcContext previous = Enchantment.procContext.get();
		// Share consumed one-use boosts across the effects of this hit.
		boolean grouped = enchantments.size() > 1;
		if (grouped) Enchantment.procContext.set(new Enchantment.ProcContext(attacker));
		try {
			for (Enchantment effect : new ArrayList<>(enchantments)) {
				if (!cursesOnly || effect.curse()) {
					damage = effect.proc(effect instanceof Crystal ? this : procWeapon, attacker, defender, damage);
				}
			}
			return damage;
		} finally {
			if (grouped) {
				if (previous == null) Enchantment.procContext.remove();
				else Enchantment.procContext.set(previous);
			}
		}
	}

	public void onHeroGainExp( float levelPercent, Hero hero ){
		levelPercent *= Talent.itemIDSpeedFactor(hero, this);
		if (!levelKnown && (isEquipped(hero) || this instanceof MissileWeapon)
				&& availableUsesToID <= usesToID()/2f) {
			//gains enough uses to ID over 0.5 levels
			availableUsesToID = Math.min(usesToID()/2f, availableUsesToID + levelPercent * usesToID());
		}
	}

	private static final String USES_LEFT_TO_ID = "uses_left_to_id";
	private static final String AVAILABLE_USES  = "available_uses";
	private static final String ENCHANTMENTS = "enchantments";
	private static final String ENCHANTMENT	    = "enchantment";
	private static final String ENCHANT_HARDENED = "enchant_hardened";
	private static final String CURSE_INFUSION_BONUS = "curse_infusion_bonus";
	private static final String MASTERY_POTION_BONUS = "mastery_potion_bonus";
	private static final String AUGMENT	        = "augment";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( USES_LEFT_TO_ID, usesLeftToID );
		bundle.put( AVAILABLE_USES, availableUsesToID );
		bundle.put( ENCHANTMENTS, enchantments );
		bundle.put( ENCHANT_HARDENED, enchantHardened );
		bundle.put( CURSE_INFUSION_BONUS, curseInfusionBonus );
		bundle.put( MASTERY_POTION_BONUS, masteryPotionBonus );
		bundle.put( AUGMENT, augment );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		usesLeftToID = bundle.getFloat( USES_LEFT_TO_ID );
		availableUsesToID = bundle.getFloat( AVAILABLE_USES );
		restoreEnchantments(bundle);
		enchantHardened = bundle.getBoolean( ENCHANT_HARDENED );
		curseInfusionBonus = bundle.getBoolean( CURSE_INFUSION_BONUS );
		masteryPotionBonus = bundle.getBoolean( MASTERY_POTION_BONUS );

		augment = bundle.getEnum(AUGMENT, Augment.class);
	}

	@Override
	public void reset() {
		super.reset();
		usesLeftToID = usesToID();
		availableUsesToID = usesToID()/2f;
	}

	@Override
	public boolean collect(Bag container) {
		if(super.collect(container)){
			if (Dungeon.hero != null && Dungeon.hero.isAlive() && isIdentified() && getEnchantment() != null){
				for (Enchantment effect : enchantments) {
					Catalog.setSeen(effect.getClass());
					Statistics.itemTypesDiscovered.add(effect.getClass());
				}
			}
			return true;
		} else {
			return false;
		}
	}

	@Override
	public Item identify(boolean byHero) {
		if (getEnchantment() != null && byHero && Dungeon.hero != null && Dungeon.hero.isAlive()){
			for (Enchantment effect : enchantments) {
				Catalog.setSeen(effect.getClass());
				Statistics.itemTypesDiscovered.add(effect.getClass());
			}
		}
		return super.identify(byHero);
	}

	public void setIDReady(){
		usesLeftToID = -1;
	}

	public boolean readyToIdentify(){
		return !isIdentified() && usesLeftToID <= 0;
	}

	@Override
	public float accuracyFactor(Char owner, Char target) {

		float ACC = this.ACC;

		if (owner.buff(Wayward.WaywardBuff.class) != null && getEnchantment(Wayward.class) != null){
			ACC /= 5;
		}

		int encumbrance = 0;

		if( owner instanceof Hero ){
			encumbrance = STRReq() - ((Hero)owner).STR();

			BoneSoup.BoneSoupBuff boneSoupBuff = owner.buff(BoneSoup.BoneSoupBuff.class);
			if (boneSoupBuff != null){
				ACC += Math.max(0, -encumbrance);
			}
		}

		if (encumbrance > 0) {
			ACC = (float)(ACC / Math.pow( 1.5, encumbrance ));
		}

		return ACC;
	}

	@Override
	public float delayFactor( Char owner ) {
		return baseDelay(owner) * (1f/speedMultiplier(owner));
	}

	protected float baseDelay( Char owner ){
		float delay = augment.delayFactor(this.DLY);
		if (owner instanceof Hero) {
			int encumbrance = STRReq() - ((Hero)owner).STR();
			if (encumbrance > 0){
				delay *= Math.pow( 1.2, encumbrance );
			}
		}

		return delay;
	}

	protected float speedMultiplier(Char owner ){
		float multi = RingOfFuror.attackSpeedMultiplier(owner);

		if (owner.buff(Scimitar.SwordDance.class) != null){
			multi += 0.6f;
		}

		return multi;
	}

	@Override
	public int reachFactor(Char owner) {
		int reach = RCH;
		if (owner instanceof Hero && RingOfForce.fightingUnarmed((Hero) owner)){
			reach = 1; //brawlers stance benefits from enchantments, but not innate reach
			if (!RingOfForce.unarmedGetsWeaponEnchantment((Hero) owner)){
				return reach;
			}
		}
		if (owner instanceof Hero && owner.buff(AscendedForm.AscendBuff.class) != null){
			reach += 2;
		}
		if (owner.buff(AllySoup.Shadow_Blade.class)!=null) {
			reach += 1;
		}
		if (hasEnchant(Projecting.class, owner)){
			reach += Math.round(Enchantment.genericProcChanceMultiplier(owner));
		}
		if (hasEnchant(YinYang.class, owner)) reach += 1;
		return reach;
	}

	public int STRReq(){
		return STRReq(level());
	}

	public abstract int STRReq(int lvl);

	protected static int STRReq(int tier, int lvl){
		lvl = Math.max(0, lvl);

		//strength req decreases at +1,+3,+6,+10,etc.
		return (8 + tier * 2) - (int)(Math.sqrt(8 * lvl + 1) - 1)/2;
	}

	@Override
	public int level() {
		int level = super.level();
		if (curseInfusionBonus) level += 1 + level/6;
		return level;
	}
	
	@Override
	public Item upgrade() {
		return upgrade(false);
	}
	
	public Item upgrade(boolean enchant ) {

		if (enchant){
			if (getEnchantment() == null){
				enchant(Enchantment.random());
			}
		} else if (getEnchantment() != null) {
			//chance to lose harden buff is 10/20/40/80/100% when upgrading from +6/7/8/9/10
			if (enchantHardened){
				if (level() >= 6 && Random.Float(10) < Math.pow(2, level()-6)){
					enchantHardened = false;
				}

			//chance to remove curse is a static 33%
			} else if (hasCurseEnchant()) {
				if (Random.Int(3) == 0) {
					ArrayList<Enchantment> curses = new ArrayList<>();
					for (Enchantment effect : enchantments) {
						if (effect.curse()) curses.add(effect);
					}
					removeEnchantment(Random.element(curses));
				}

			//otherwise chance to lose enchant is 10/20/40/80/100% when upgrading from +4/5/6/7/8
			} else if (level() >= 4 && Random.Float(10) < Math.pow(2, level()-4)){
				removeEnchantment(Random.element(enchantments));
			}
			//if we still have a crystal enchant, repair it (just like thrown weapon repair)
			if (getEnchantment(Crystal.class) != null){
				getEnchantment(Crystal.class).repair(this, false, 100);
			}
		}
		
		cursed = false;

		return super.upgrade();
	}
	
	@Override
	public String name() {
		if (isEquipped(Dungeon.hero) && !hasCurseEnchant() && Dungeon.hero.buff(HolyWeapon.HolyWepBuff.class) != null
			&& (Dungeon.hero.subClass != HeroSubClass.PALADIN || getEnchantment() == null)){
				return EffectText.name(HolyWeapon.class, "ench_name", super.name(), HOLY);
			} else {
				return enchantedName(super.name());

		}
	}
	
	@Override
	public Item random() {
		//+0: 75% (3/4)
		//+1: 20% (4/20)
		//+2: 5%  (1/20)
		int n = 0;
		if (Random.Int(4) == 0) {
			n++;
			if (Random.Int(5) == 0) {
				n++;
			}
		}
		level(n);

		//we use a separate RNG here so that variance due to things like parchment scrap
		//does not affect levelgen
		Random.pushGenerator(Random.Long());

			//30% chance to be cursed
			//10% chance to be enchanted
			float effectRoll = Random.Float();
			if (effectRoll < 0.3f * ParchmentScrap.curseChanceMultiplier()) {
				enchant(Enchantment.randomCurse());
				cursed = true;
			} else if (effectRoll >= 1f - (0.1f * ParchmentScrap.enchantChanceMultiplier())){
				enchant();
			}

		Random.popGenerator();

		return this;
	}
	
	protected String enchantedName(String name) {
		for (Enchantment effect : enchantments) {
			if (cursedKnown || !effect.curse()) name = effect.name(name);
		}
		return name;
	}

	protected String enchantmentInfo() {
		String info = "";
		for (Enchantment effect : enchantments) {
			if (cursedKnown || !effect.curse()) {
				info += "\n\n" + Messages.capitalize(Messages.get(Weapon.class, "enchanted", effect.name()));
				if (enchantHardened) info += " " + Messages.get(Weapon.class, "enchant_hardened");
				info += " " + effect.desc();
			}
		}
		if (info.isEmpty() && enchantHardened) info += "\n\n" + Messages.get(Weapon.class, "hardened_no_enchant");
		return info;
	}

	/** First stored effect; use the list or typed lookup when processing effects. */
	public Enchantment getEnchantment() {
		return enchantments.isEmpty() ? null : enchantments.get(0);
	}

	public <T extends Enchantment> T getEnchantment(Class<T> type) {
		for (Enchantment effect : enchantments) {
			if (effect.getClass() == type) return type.cast(effect);
		}
		return null;
	}

	/** Removes one stored effect without disturbing the remaining effects. */
	public boolean removeEnchantment(Enchantment effect) {
		if (!enchantments.remove(effect)) return false;
		onEnchantmentChanged(null);
		return true;
	}

	public boolean removeCurseEnchantments() {
		boolean removed = false;
		for (Enchantment effect : new ArrayList<>(enchantments)) {
			if (effect.curse()) removed |= removeEnchantment(effect);
		}
		return removed;
	}

	/** Item transformations inherit the whole set; this is not an application of a new effect. */
	public Weapon copyEnchantmentsFrom(Weapon source) {
		ArrayList<Enchantment> copy = new ArrayList<>(source.enchantments);
		enchantments.clear();
		for (Enchantment effect : copy) {
			if (getEnchantment(effect.getClass()) == null) enchantments.add(effect);
		}
		if (enchantments.isEmpty()) onEnchantmentChanged(null);
		else for (Enchantment effect : new ArrayList<>(enchantments)) onEnchantmentChanged(effect);
		return this;
	}

	private void restoreEnchantments(Bundle bundle) {
		enchantments.clear();
		if (bundle.contains(ENCHANTMENTS)) {
			for (Bundlable effect : bundle.getCollection(ENCHANTMENTS)) {
				if (effect instanceof Enchantment && getEnchantment(((Enchantment) effect).getClass()) == null) {
					enchantments.add((Enchantment) effect);
				}
			}
		} else {
			Enchantment effect = (Enchantment) bundle.get(ENCHANTMENT);
			if (effect != null) enchantments.add(effect);
		}
	}

	public Weapon enchant( Enchantment ench ) {
		return enchant(ench, 1);
	}

	public Weapon enchant(Enchantment ench, int priority) {
		return enchant(ench, priority, null);
	}

	/** priority is the capacity for this application, not a stored weapon property.
	 * When a replacement choice is required, onApplied runs after the player chooses.
	 * Passing null clears every enchantment without opening a selection window. */
	public Weapon enchant(Enchantment ench, int priority, Callback onApplied) {
		if (priority < 1) throw new IllegalArgumentException("Enchantment priority must be positive");
		if (ench != null && getEnchantment(ench.getClass()) != null) {
			if (onApplied != null) onApplied.call();
			return this;
		}
		if (ench == null || enchantments.size() < priority || enchantments.size() <= 1) {
			applyEnchantment(ench, enchantments.size() < priority ? -1 : 0, onApplied);
		} else {
			ArrayList<Enchantment> choices = new ArrayList<>(enchantments);
			String[] names = new String[choices.size()];
			String[] descriptions = new String[choices.size()];
			for (int i = 0; i < choices.size(); i++) {
				names[i] = choices.get(i).name();
				descriptions[i] = choices.get(i).desc();
			}
			WndReplaceEffect.show(this, ench.name(), names, descriptions, index -> {
				int slot = index < enchantments.size() && enchantments.get(index) == choices.get(index)
						? index : enchantments.indexOf(choices.get(index));
				if (slot >= 0) applyEnchantment(ench, slot, onApplied);
				else enchant(ench, priority, onApplied);
			});
		}
		return this;
	}

	private void applyEnchantment(Enchantment ench, int slot, Callback onApplied) {
		if (ench != null && getEnchantment(ench.getClass()) != null) {
			if (onApplied != null) onApplied.call();
			return;
		}
		if (ench == null) enchantments.clear();
		else if (slot < 0) enchantments.add(ench);
		else enchantments.set(slot, ench);
		onEnchantmentChanged(ench);
		if (onApplied != null) onApplied.call();
	}

	/** Subclass bookkeeping runs only after the enchantment has actually changed. */
	protected void onEnchantmentChanged(Enchantment ench) {
		if (!hasCurseEnchant()) curseInfusionBonus = false;
		updateQuickslot();
		if (ench != null && isIdentified() && Dungeon.hero != null
				&& Dungeon.hero.isAlive() && Dungeon.hero.belongings.contains(this)){
			Catalog.setSeen(ench.getClass());
			Statistics.itemTypesDiscovered.add(ench.getClass());
		}
	}

	public Weapon enchant() {
		return enchant(1);
	}

	public Weapon enchant(int priority) {
		return enchant(priority, null);
	}

	public Weapon enchant(int priority, Callback onApplied) {
		ArrayList<Class<?>> available = new ArrayList<>();
		available.addAll(Arrays.asList(Enchantment.common));
		available.addAll(Arrays.asList(Enchantment.uncommon));
		available.addAll(Arrays.asList(Enchantment.rare));
		available.removeAll(Arrays.asList(enchantmentTypes()));
		if (available.isEmpty()) {
			if (onApplied != null) onApplied.call();
			return this;
		}
		Enchantment ench = Enchantment.random(enchantmentTypes());
		if (getEnchantment(ench.getClass()) != null) {
			ench = (Enchantment) Reflection.newInstance(Random.element(available));
		}
		return enchant(ench, priority, onApplied);
	}

	@SuppressWarnings("unchecked")
	public Class<? extends Enchantment>[] enchantmentTypes() {
		Class<? extends Enchantment>[] types = new Class[enchantments.size()];
		for (int i = 0; i < types.length; i++) types[i] = enchantments.get(i).getClass();
		return types;
	}

	public boolean hasEnchant(Class<? extends Enchantment> type, Char owner) {
		if (owner.buff(MagicImmune.class) != null) return false;
		Enchantment effect = getEnchantment(type);
		boolean suppressed = effect != null && !effect.curse()
				&& owner instanceof Hero && isEquipped((Hero) owner)
				&& owner.buff(HolyWeapon.HolyWepBuff.class) != null
				&& ((Hero) owner).subClass != HeroSubClass.PALADIN;
		if (suppressed) return false;
		if (owner.buff(BodyForm.BodyFormBuff.class) != null
				&& owner.buff(BodyForm.BodyFormBuff.class).enchant() != null
				&& owner.buff(BodyForm.BodyFormBuff.class).enchant().getClass() == type) return true;
		return effect != null;
	}

	// General status queries also work while magic immune.
	public boolean hasGoodEnchant() {
		for (Enchantment effect : enchantments) if (!effect.curse()) return true;
		return false;
	}

	public boolean hasCurseEnchant() {
		for (Enchantment effect : enchantments) if (effect.curse()) return true;
		return false;
	}

	private static ItemSprite.Glowing HOLY = new ItemSprite.Glowing( 0xFFFF00 );

	@Override
	public ItemSprite.Glowing glowing() {
		if (isEquipped(Dungeon.hero) && !hasCurseEnchant() && Dungeon.hero.buff(HolyWeapon.HolyWepBuff.class) != null
				&& (Dungeon.hero.subClass != HeroSubClass.PALADIN || getEnchantment() == null)){
			return HOLY;
		} else {
			ArrayList<ItemSprite.Glowing> glows = new ArrayList<>();
			for (Enchantment effect : enchantments) {
				if (cursedKnown || !effect.curse()) glows.add(effect.glowing());
			}
			return ItemSprite.Glowing.combine(glows);
		}
	}

	public static abstract class Enchantment implements Bundlable {

		private static final ThreadLocal<ProcContext> procContext = new ThreadLocal<>();

		private static class ProcContext {
			final Char attacker;
			Float multiplier;

			ProcContext(Char attacker) {
				this.attacker = attacker;
			}
		}

		public static final Class<?>[] common = new Class<?>[]{
				Blazing.class, Chilling.class, Kinetic.class, Shocking.class, Venomous.class
		};

		public static final Class<?>[] uncommon = new Class<?>[]{
				Blocking.class, Blooming.class, Eldritch.class, Elastic.class,
				Lucky.class, Projecting.class, Unstable.class, Vorpal.class
		};

		public static final Class<?>[] rare = new Class<?>[]{
				Corrupting.class, Crystal.class, Grim.class, Vampiric.class
		};

		public static final float[] typeChances = new float[]{
				50, //10.0% each
				40, //5.0% each
				10  //2.5% each
		};

		public static final Class<?>[] curses = new Class<?>[]{
				Annoying.class, Displacing.class, Dazzling.class, Explosive.class, Friendly.class,
				Polarized.class, Pressurized.class, Sacrificial.class, Wayward.class, Wondrous.class
		};

		public static final Class<?>[] ex = new Class<?>[]{
				Destiny.class, FortuneBloom.class, RockGuarding.class, TriElement.class, YinYang.class
		};

			
		public abstract int proc( Weapon weapon, Char attacker, Char defender, int damage );

		protected float procChanceMultiplier( Char attacker ){
			float multi = genericProcChanceMultiplier(attacker);
			if (attacker instanceof Hero && ((Hero) attacker).belongings.attackingWeapon() instanceof MeleeWeapon){
				multi *= Arrow.enchantPowerMultiplier(attacker);
			}
			return multi;
		}

		public static float genericProcChanceMultiplier( Char attacker ){
			ProcContext context = procContext.get();
			if (context != null && context.attacker == attacker && context.multiplier != null) {
				return context.multiplier;
			}
			float multi = RingOfArcana.enchantPowerMultiplier(attacker);

			Berserk rage = attacker.buff(Berserk.class);
			if (rage != null) {
				multi = rage.enchantFactor(multi);
			}

			if (attacker.buff(RunicBlade.RunicSlashTracker.class) != null){
				multi += attacker.buff(RunicBlade.RunicSlashTracker.class).boost;
				attacker.buff(RunicBlade.RunicSlashTracker.class).detach();
			}

			if (attacker.buff(RunicLance.RunicLanceTracker.class) != null){
				multi += attacker.buff(RunicLance.RunicLanceTracker.class).boost;
				attacker.buff(RunicLance.RunicLanceTracker.class).detach();
			}

			if (attacker.buff(Smite.SmiteTracker.class) != null){
				multi += 3f;
			}

			if (attacker.buff(ElementalStrike.DirectedPowerTracker.class) != null){
				multi += attacker.buff(ElementalStrike.DirectedPowerTracker.class).enchBoost;
				attacker.buff(ElementalStrike.DirectedPowerTracker.class).detach();
			}

			if (attacker.buff(Talent.SpiritBladesTracker.class) != null
					&& ((Hero)attacker).pointsInTalent(Talent.SPIRIT_BLADES) == 4){
				multi += 0.1f;
			}
			if (attacker.buff(Talent.StrikingWaveTracker.class) != null
					&& ((Hero)attacker).pointsInTalent(Talent.STRIKING_WAVE) == 4){
				multi += 0.2f;
			}

			if (context != null && context.attacker == attacker) context.multiplier = multi;
			return multi;
		}

		public String name() {
			if (!curse())
				return EffectText.color(Messages.get(this, "name", Messages.get(this, "enchant")), glowing());
			else
				return EffectText.color(Messages.get(this, "name", Messages.get(Item.class, "curse")), glowing());
		}

		public String name( String weaponName ) {
			return EffectText.name(this, "name", weaponName, glowing());
		}

		public String desc() {
			return Messages.get(this, "desc");
		}

		public boolean curse() {
			return false;
		}

		@Override
		public void restoreFromBundle( Bundle bundle ) {
		}

		@Override
		public void storeInBundle( Bundle bundle ) {
		}
		
		public abstract ItemSprite.Glowing glowing();
		
		@SuppressWarnings("unchecked")
		public static Enchantment random( Class<? extends Enchantment> ... toIgnore ) {
			switch(Random.chances(typeChances)){
				case 0: default:
					return randomCommon( toIgnore );
				case 1:
					return randomUncommon( toIgnore );
				case 2:
					return randomRare( toIgnore );
			}
		}
		
		@SuppressWarnings("unchecked")
		public static Enchantment randomCommon( Class<? extends Enchantment> ... toIgnore ) {
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(common));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}
		
		@SuppressWarnings("unchecked")
		public static Enchantment randomUncommon( Class<? extends Enchantment> ... toIgnore ) {
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(uncommon));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}
		
		@SuppressWarnings("unchecked")
		public static Enchantment randomRare( Class<? extends Enchantment> ... toIgnore ) {
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(rare));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return random();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}

		@SuppressWarnings("unchecked")
		public static Enchantment randomCurse( Class<? extends Enchantment> ... toIgnore ){
			ArrayList<Class<?>> enchants = new ArrayList<>(Arrays.asList(curses));
			enchants.removeAll(Arrays.asList(toIgnore));
			if (enchants.isEmpty()) {
				return randomCurse();
			} else {
				return (Enchantment) Reflection.newInstance(Random.element(enchants));
			}
		}
		
	}
}
