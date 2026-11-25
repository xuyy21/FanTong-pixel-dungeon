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

package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Magic_mark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Momentum;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.ShadowClone;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.AuraOfProtection;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.BodyForm;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.HolyWard;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.LifeLinkSpell;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.PrismaticImage;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.GoldenKing;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.LivingVines;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.Magic_Rolling;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.Magic_Steps;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.EX_glyphs.WaterMoon;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.AntiEntropy;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Bulk;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Corrosion;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Displacement;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Metabolism;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Multiplicity;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Overgrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Stench;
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
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.food.BoneSoup;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfArcana;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.messages.EffectText;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndReplaceEffect;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;

public class Armor extends EquipableItem {

	protected static final String AC_DETACH       = "DETACH";
	
	public enum Augment {
		EVASION (2f , -1f),
		DEFENSE (-2f, 1f),
		NONE	(0f   ,  0f);
		
		private float evasionFactor;
		private float defenceFactor;
		
		Augment(float eva, float df){
			evasionFactor = eva;
			defenceFactor = df;
		}
		
		public int evasionFactor(int level){
			return Math.round((2 + level) * evasionFactor);
		}
		
		public int defenseFactor(int level){
			return Math.round((2 + level) * defenceFactor);
		}
	}
	
	public Augment augment = Augment.NONE;
	
	/** Effects run in list order. inscribe(...) uses a default capacity of one. */
	public final ArrayList<Glyph> glyphs = new ArrayList<>();
	public boolean glyphHardened = false;
	public boolean curseInfusionBonus = false;
	public boolean masteryPotionBonus = false;
	
	protected BrokenSeal seal;
	// The one glyph owned by the attached seal; other glyphs belong to the armor.
	protected Glyph sealGlyph;
	
	public int tier;
	
	private static final int USES_TO_ID = 10;
	private float usesLeftToID = USES_TO_ID;
	private float availableUsesToID = USES_TO_ID/2f;
	
	public Armor( int tier ) {
		this.tier = tier;
	}
	
	private static final String USES_LEFT_TO_ID = "uses_left_to_id";
	private static final String AVAILABLE_USES  = "available_uses";
	private static final String GLYPHS = "glyphs";
	private static final String GLYPH			= "glyph";
	private static final String GLYPH_HARDENED	= "glyph_hardened";
	private static final String CURSE_INFUSION_BONUS = "curse_infusion_bonus";
	private static final String MASTERY_POTION_BONUS = "mastery_potion_bonus";
	private static final String SEAL            = "seal";
	private static final String SEAL_GLYPH_ATTACHED = "seal_glyph_attached";
	private static final String AUGMENT			= "augment";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( USES_LEFT_TO_ID, usesLeftToID );
		bundle.put( AVAILABLE_USES, availableUsesToID );
		bundle.put( GLYPHS, glyphs );
		bundle.put( GLYPH_HARDENED, glyphHardened );
		bundle.put( CURSE_INFUSION_BONUS, curseInfusionBonus );
		bundle.put( MASTERY_POTION_BONUS, masteryPotionBonus );
		bundle.put( SEAL, seal);
		bundle.put(SEAL_GLYPH_ATTACHED, sealGlyph != null && glyphs.contains(sealGlyph));
		bundle.put( AUGMENT, augment);
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle(bundle);
		usesLeftToID = bundle.getInt( USES_LEFT_TO_ID );
		availableUsesToID = bundle.getInt( AVAILABLE_USES );
		restoreGlyphs(bundle);
		glyphHardened = bundle.getBoolean(GLYPH_HARDENED);
		curseInfusionBonus = bundle.getBoolean( CURSE_INFUSION_BONUS );
		masteryPotionBonus = bundle.getBoolean( MASTERY_POTION_BONUS );
		seal = (BrokenSeal)bundle.get(SEAL);
		sealGlyph = null;
		if (seal != null && seal.getGlyph() != null
				&& (!bundle.contains(SEAL_GLYPH_ATTACHED) || bundle.getBoolean(SEAL_GLYPH_ATTACHED))) {
			sealGlyph = getGlyph(seal.getGlyph().getClass());
			seal.setGlyph(sealGlyph);
		}
		
		augment = bundle.getEnum(AUGMENT, Augment.class);
	}

	@Override
	public void reset() {
		super.reset();
		usesLeftToID = USES_TO_ID;
		availableUsesToID = USES_TO_ID/2f;
		//armor can be kept in bones between runs, the seal cannot.
		seal = null;
		sealGlyph = null;
	}

	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions(hero);
		if (seal != null) actions.add(AC_DETACH);
		return actions;
	}

	@Override
	public void execute(Hero hero, String action) {

		super.execute(hero, action);

		if (action.equals(AC_DETACH) && seal != null){
			BrokenSeal detaching = detachSeal();
			GLog.i( Messages.get(Armor.class, "detach_seal") );
			hero.sprite.operate(hero.pos);
			if (!detaching.collect()){
				Dungeon.level.drop(detaching, hero.pos);
			}
			updateQuickslot();
		}
	}

	@Override
	public boolean collect(Bag container) {
		if(super.collect(container)){
			if (Dungeon.hero != null && Dungeon.hero.isAlive() && isIdentified() && getGlyph() != null){
				for (Glyph effect : glyphs) {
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
		if (getGlyph() != null && byHero && Dungeon.hero != null && Dungeon.hero.isAlive()){
			for (Glyph effect : glyphs) {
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
	public boolean doEquip( Hero hero ) {

		// 15/25% chance
		if (hero.heroClass != HeroClass.CLERIC && hero.hasTalent(Talent.HOLY_INTUITION)
				&& cursed && !cursedKnown
				&& Random.Int(20) < 1 + 2*hero.pointsInTalent(Talent.HOLY_INTUITION)){
			cursedKnown = true;
			GLog.p(Messages.get(this, "curse_detected"));
			return false;
		}

		detach(hero.belongings.backpack);

		Armor oldArmor = hero.belongings.armor;
		if (hero.belongings.armor == null || hero.belongings.armor.doUnequip( hero, true, false )) {
			
			hero.belongings.armor = this;
			
			cursedKnown = true;
			if (cursed) {
				equipCursed( hero );
				GLog.n( Messages.get(Armor.class, "equip_cursed") );
			}
			
			((HeroSprite)hero.sprite).updateArmor();
			activate(hero);
			Talent.onItemEquipped(hero, this);
			hero.spend( timeToEquip( hero ) );

			if (Dungeon.hero.heroClass == HeroClass.WARRIOR && checkSeal() == null){
				BrokenSeal seal = oldArmor != null ? oldArmor.checkSeal() : null;
				if (seal != null && (!cursed || (seal.getGlyph() != null && seal.getGlyph().curse()))){

					GameScene.show(new WndOptions(new ItemSprite(ItemSpriteSheet.SEAL),
							Messages.titleCase(seal.trueName()),
							Messages.get(Armor.class, "seal_transfer"),
							Messages.get(Armor.class, "seal_transfer_yes"),
							Messages.get(Armor.class, "seal_transfer_no")){
						@Override
						protected void onSelect(int index) {
							super.onSelect(index);
							if (index == 0){
								seal.affixToArmor(Armor.this, oldArmor);
								updateQuickslot();
							}
							super.hide();
						}

						@Override
						public void hide() {
							//do nothing, must press button
						}
					});
				} else {
					hero.next();
				}
			} else {
				hero.next();
			}
			return true;
			
		} else {
			
			collect( hero.belongings.backpack );
			return false;
			
		}
	}

	@Override
	public void activate(Char ch) {
		if (seal != null) Buff.affect(ch, BrokenSeal.WarriorShield.class).setArmor(this);
	}

	public void affixSeal(BrokenSeal seal){
		affixSeal(seal, null);
	}

	public void affixSeal(BrokenSeal seal, Callback onApplied){
		this.seal = seal;
		sealGlyph = null;
		if (seal.level() > 0){
			//doesn't trigger upgrading logic such as affecting curses/glyphs
			int newLevel = trueLevel()+1;
			level(newLevel);
			Badges.validateItemLevelAquired(this);
		}
		if (isEquipped(Dungeon.hero)){
			Buff.affect(Dungeon.hero, BrokenSeal.WarriorShield.class).setArmor(this);
		}
		Glyph incoming = seal.getGlyph();
		if (incoming != null && getGlyph(incoming.getClass()) == null) {
			int priority = Dungeon.hero == null ? 1 : Math.max(1, Dungeon.hero.pointsInTalent(Talent.RUNIC_TRANSFERENCE));
			inscribe(incoming, priority, () -> {
				if (this.seal == seal) {
					sealGlyph = getGlyph(incoming.getClass());
					seal.setGlyph(sealGlyph);
				}
				if (onApplied != null) onApplied.call();
			});
		} else if (onApplied != null) {
			onApplied.call();
		}
		updateQuickslot();
	}

	public BrokenSeal detachSeal(){
		if (seal != null){

			if (isEquipped(Dungeon.hero)) {
				BrokenSeal.WarriorShield sealBuff = Dungeon.hero.buff(BrokenSeal.WarriorShield.class);
				if (sealBuff != null) sealBuff.setArmor(null);
			}

			BrokenSeal detaching = seal;
			Glyph carried = sealGlyph;
			seal = null;
			sealGlyph = null;

			if (detaching.level() > 0){
				degrade();
			}
			if (detaching.canTransferGlyph()){
				if (carried != null) glyphs.remove(carried);
			} else {
				detaching.setGlyph(null);
			}
			updateQuickslot();
			return detaching;
		} else {
			return null;
		}
	}

	public BrokenSeal checkSeal(){
		return seal;
	}

	@Override
	public boolean doUnequip( Hero hero, boolean collect, boolean single ) {
		if (super.doUnequip( hero, collect, single )) {

			hero.belongings.armor = null;
			if (hero.sprite!=null) ((HeroSprite)hero.sprite).updateArmor();

			BrokenSeal.WarriorShield sealBuff = hero.buff(BrokenSeal.WarriorShield.class);
			if (sealBuff != null) sealBuff.setArmor(null);

			return true;

		} else {

			return false;

		}
	}
	
	@Override
	public boolean isEquipped( Hero hero ) {
		return hero != null && hero.belongings.armor() == this;
	}

	public final int DRMax(){
		return DRMax(buffedLvl());
	}

	public int DRMax(int lvl){
		if (Dungeon.isChallenged(Challenges.NO_ARMOR)){
			return 1 + tier + lvl + augment.defenseFactor(lvl);
		}

		int max = tier * (2 + lvl) + augment.defenseFactor(lvl);
		if (lvl > max){
			return ((lvl - max)+1)/2;
		} else {
			return max;
		}
	}

	public final int DRMin(){
		return DRMin(buffedLvl());
	}

	public int DRMin(int lvl){
		if (Dungeon.isChallenged(Challenges.NO_ARMOR)){
			return 0;
		}

		int max = DRMax(lvl);
		if (lvl >= max){
			return (lvl - max);
		} else {
			return lvl;
		}
	}

	//This exists so we can test what a char's base evasion would be without armor affecting it
	//more ugly static vars yaaay~
	public static boolean testingNoArmDefSkill = false;

	public float evasionFactor( Char owner, float evasion ){
		if (testingNoArmDefSkill) return evasion;

		if (hasGlyph(Stone.class, owner) && !Stone.testingEvasion()){
			return 0;
		}
		
		if (owner instanceof Hero){
			int aEnc = STRReq() - ((Hero) owner).STR();
			if (aEnc > 0) evasion /= Math.pow(1.5, aEnc);
			
			Momentum momentum = owner.buff(Momentum.class);
			if (momentum != null){
				evasion += momentum.evasionBonus(((Hero) owner).lvl, Math.max(0, -aEnc));
			}

			BoneSoup.BoneSoupBuff boneSoupBuff = owner.buff(BoneSoup.BoneSoupBuff.class);
			if (boneSoupBuff != null){
				evasion += Math.max(0, -aEnc);
			}
		}
		
		return evasion + augment.evasionFactor(buffedLvl());
	}
	
	public float speedFactor( Char owner, float speed ){
		
		if (owner instanceof Hero) {
			int aEnc = STRReq() - ((Hero) owner).STR();
			if (aEnc > 0) speed /= Math.pow(1.2, aEnc);
		}

		return speed;
		
	}

	@Override
	public int level() {
		int level = super.level();
		//TODO warrior's seal upgrade should probably be considered here too
		// instead of being part of true level
		if (curseInfusionBonus) level += 1 + level/6;
		return level;
	}

	@Override
	public int buffedLvl() {
		if (curUser!=null && curUser.buff(Magic_mark.MagicianAbility.MagicArmor.MagicArmorBuff.class)!=null)
			return super.buffedLvl() + 3;
		else return super.buffedLvl();
	}
	
	@Override
	public Item upgrade() {
		return upgrade( false );
	}
	
	public Item upgrade( boolean inscribe ) {

		if (inscribe){
			if (getGlyph() == null){
				inscribe( Glyph.random() );
			}
		} else if (getGlyph() != null) {
			//chance to lose harden buff is 10/20/40/80/100% when upgrading from +6/7/8/9/10
			if (glyphHardened) {
				if (level() >= 6 && Random.Float(10) < Math.pow(2, level()-6)){
					glyphHardened = false;
				}

			//chance to remove curse is a static 33%
			} else if (hasCurseGlyph()){
				if (Random.Int(3) == 0) {
					ArrayList<Glyph> curses = new ArrayList<>();
					for (Glyph effect : glyphs) {
						if (effect.curse()) curses.add(effect);
					}
					removeGlyph(Random.element(curses));
				}

			//otherwise chance to lose glyph is 10/20/40/80/100% when upgrading from +4/5/6/7/8
			} else {

				//the chance from +4/5, and then +6 can be set to 0% with metamorphed runic transference
				int lossChanceStart = 4;
				if (Dungeon.hero != null && Dungeon.hero.heroClass != HeroClass.WARRIOR && Dungeon.hero.hasTalent(Talent.RUNIC_TRANSFERENCE)){
					lossChanceStart += 1+Dungeon.hero.pointsInTalent(Talent.RUNIC_TRANSFERENCE);
				}

				if (level() >= lossChanceStart && Random.Float(10) < Math.pow(2, level()-4)) {
					removeGlyph(Random.element(glyphs));
				}
			}
		}
		
		cursed = false;

		if (seal != null && seal.level() == 0)
			seal.upgrade();

		return super.upgrade();
	}
	
	public int proc( Char attacker, Char defender, int damage ) {

		if (defender.buff(MagicImmune.class) == null) {
			Glyph trinityGlyph = null;
            //only when it's the hero or a char that uses the hero's armor
            if (Dungeon.hero.buff(BodyForm.BodyFormBuff.class) != null
                    && (defender == Dungeon.hero || defender instanceof PrismaticImage || defender instanceof ShadowClone.ShadowAlly)){
                trinityGlyph = Dungeon.hero.buff(BodyForm.BodyFormBuff.class).glyph();
                if (trinityGlyph != null && getGlyph(trinityGlyph.getClass()) != null){
                    trinityGlyph = null;
                }
            }

			if (defender instanceof Hero && isEquipped((Hero) defender)
					&& defender.buff(HolyWard.HolyArmBuff.class) != null){
				for (Glyph effect : new ArrayList<>(glyphs)) {
					if (((Hero) defender).subClass == HeroSubClass.PALADIN || effect.curse()) {
						damage = effect.proc(this, attacker, defender, damage);
					}
				}
				if (trinityGlyph != null){
					damage = trinityGlyph.proc( this, attacker, defender, damage );
				}
				int blocking = ((Hero) defender).subClass == HeroSubClass.PALADIN ? 3 : 1;
				damage -= Math.round(blocking * Glyph.genericProcChanceMultiplier(defender));

			} else {
				for (Glyph effect : new ArrayList<>(glyphs)) {
					damage = effect.proc(this, attacker, defender, damage);
				}
				if (trinityGlyph != null){
					damage = trinityGlyph.proc( this, attacker, defender, damage );
				}
				//so that this effect procs for allies using this armor via aura of protection
				if (defender.alignment == Dungeon.hero.alignment
						&& (Dungeon.hero.buff(AuraOfProtection.AuraBuff.class) != null || Dungeon.hero.buff(com.shatteredpixel.shatteredpixeldungeon.runes.spells.AuraOfProtection.AuraBuff.class) != null)
						&& (Dungeon.level.distance(defender.pos, Dungeon.hero.pos) <= 2 || defender.buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null)
						&& Dungeon.hero.buff(HolyWard.HolyArmBuff.class) != null) {
					int blocking = Dungeon.hero.subClass == HeroSubClass.PALADIN ? 3 : 1;
					damage -= Math.round(blocking * Glyph.genericProcChanceMultiplier(defender));
				}
			}
			damage = Math.max(damage, 0);
		}
		
		if (!levelKnown && defender == Dungeon.hero) {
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
					GLog.p(Messages.get(Armor.class, "identify"));
					Badges.validateItemLevelAquired(this);
				}
			}
		}
		
		return damage;
	}
	
	@Override
	public void onHeroGainExp(float levelPercent, Hero hero) {
		levelPercent *= Talent.itemIDSpeedFactor(hero, this);
		if (!levelKnown && isEquipped(hero) && availableUsesToID <= USES_TO_ID/2f) {
			//gains enough uses to ID over 0.5 levels
			availableUsesToID = Math.min(USES_TO_ID/2f, availableUsesToID + levelPercent * USES_TO_ID);
		}
	}
	
	@Override
	public String name() {
		if (isEquipped(Dungeon.hero) && !hasCurseGlyph() && Dungeon.hero.buff(HolyWard.HolyArmBuff.class) != null
			&& (Dungeon.hero.subClass != HeroSubClass.PALADIN || getGlyph() == null)){
				return EffectText.name(HolyWard.class, "glyph_name", super.name(), HOLY);
			} else {
				return inscribedName(super.name());

		}
	}
	
	@Override
	public String info() {
		String info = super.info();
		
		if (levelKnown) {

			info += "\n\n" + Messages.get(Armor.class, "curr_absorb", tier, DRMin(), DRMax(), STRReq());
			
			if (Dungeon.hero != null && STRReq() > Dungeon.hero.STR()) {
				info += " " + Messages.get(Armor.class, "too_heavy");
			}
		} else {
			info += "\n\n" + Messages.get(Armor.class, "avg_absorb", tier, DRMin(0), DRMax(0), STRReq(0));

			if (Dungeon.hero != null && STRReq(0) > Dungeon.hero.STR()) {
				info += " " + Messages.get(Armor.class, "probably_too_heavy");
			}
		}

		switch (augment) {
			case EVASION:
				info += " " + Messages.get(Armor.class, "evasion");
				break;
			case DEFENSE:
				info += " " + Messages.get(Armor.class, "defense");
				break;
			case NONE:
		}

		if (isEquipped(Dungeon.hero) && !hasCurseGlyph() && Dungeon.hero.buff(HolyWard.HolyArmBuff.class) != null
				&& (Dungeon.hero.subClass != HeroSubClass.PALADIN || getGlyph() == null)){
			info += "\n\n" + Messages.capitalize(Messages.get(Armor.class, "inscribed", EffectText.color(Messages.get(HolyWard.class, "glyph_name", Messages.get(Glyph.class, "glyph")), HOLY)));
			info += " " + Messages.get(HolyWard.class, "glyph_desc");
		} else {
			info += glyphInfo();
		}
		
		if (cursed && isEquipped( Dungeon.hero )) {
			info += "\n\n" + Messages.get(Armor.class, "cursed_worn");
		} else if (cursedKnown && cursed) {
			info += "\n\n" + Messages.get(Armor.class, "cursed");
		} else if (!isIdentified() && cursedKnown){
			if (hasCurseGlyph()) {
				info += "\n\n" + Messages.get(Armor.class, "weak_cursed");
			} else {
				info += "\n\n" + Messages.get(Armor.class, "not_cursed");
			}
		}

		if (seal != null) {
			info += "\n\n" + Messages.get(Armor.class, "seal_attached", seal.maxShield(tier, level()));
		}

		return info;
	}

	@Override
	public Emitter emitter() {
		if (seal == null) return super.emitter();
		Emitter emitter = new Emitter();
		emitter.pos(film.width(image)/2f + 2f, film.height(image)/3f);
		emitter.fillTarget = false;
		emitter.pour(Speck.factory( Speck.RED_LIGHT ), 0.6f);
		return emitter;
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
			//15% chance to be inscribed
			float effectRoll = Random.Float();
			if (effectRoll < 0.3f * ParchmentScrap.curseChanceMultiplier()) {
				inscribe(Glyph.randomCurse());
				cursed = true;
			} else if (effectRoll >= 1f - (0.15f * ParchmentScrap.enchantChanceMultiplier())){
				inscribe();
			}

		Random.popGenerator();

		return this;
	}

	public int STRReq(){
		return STRReq(level());
	}

	public int STRReq(int lvl){
		int req = STRReq(tier, lvl);
		if (masteryPotionBonus){
			req -= 2;
		}
		return req;
	}

	protected static int STRReq(int tier, int lvl){
		lvl = Math.max(0, lvl);

		//strength req decreases at +1,+3,+6,+10,etc.
		return (8 + Math.round(tier * 2)) - (int)(Math.sqrt(8 * lvl + 1) - 1)/2;
	}
	
	@Override
	public int value() {
		if (seal != null) return 0;

		int price = 20 * tier;
		if (hasGoodGlyph()) {
			price *= 1.5;
		}
		if (cursedKnown && (cursed || hasCurseGlyph())) {
			price /= 2;
		}
		if (levelKnown && level() > 0) {
			price *= (level() + 1);
		}
		if (price < 1) {
			price = 1;
		}
		return price;
	}

	protected String inscribedName(String name) {
		for (Glyph effect : glyphs) {
			if (cursedKnown || !effect.curse()) name = effect.name(name);
		}
		return name;
	}

	protected String glyphInfo() {
		String info = "";
		for (Glyph effect : glyphs) {
			if (cursedKnown || !effect.curse()) {
				info += "\n\n" + Messages.capitalize(Messages.get(Armor.class, "inscribed", effect.name()));
				if (glyphHardened) info += " " + Messages.get(Armor.class, "glyph_hardened");
				info += " " + effect.desc();
			}
		}
		if (info.isEmpty() && glyphHardened) info += "\n\n" + Messages.get(Armor.class, "hardened_no_glyph");
		return info;
	}

	/** First stored effect; use the list or typed lookup when processing effects. */
	public Glyph getGlyph() {
		return glyphs.isEmpty() ? null : glyphs.get(0);
	}

	public <T extends Glyph> T getGlyph(Class<T> type) {
		for (Glyph effect : glyphs) {
			if (effect.getClass() == type) return type.cast(effect);
		}
		return null;
	}

	public boolean removeGlyph(Glyph effect) {
		if (!glyphs.remove(effect)) return false;
		if (effect == sealGlyph) {
			sealGlyph = null;
			if (seal != null) seal.setGlyph(null);
		}
		if (!hasCurseGlyph()) curseInfusionBonus = false;
		updateQuickslot();
		return true;
	}

	public boolean removeCurseGlyphs() {
		boolean removed = false;
		for (Glyph effect : new ArrayList<>(glyphs)) {
			if (effect.curse()) removed |= removeGlyph(effect);
		}
		return removed;
	}

	/** Inheritance preserves all glyphs and rebinds an existing seal's ownership by type. */
	public Armor copyGlyphsFrom(Armor source) {
		ArrayList<Glyph> copy = new ArrayList<>(source.glyphs);
		Glyph oldSealGlyph = sealGlyph;
		glyphs.clear();
		for (Glyph effect : copy) {
			if (getGlyph(effect.getClass()) == null) glyphs.add(effect);
		}
		if (oldSealGlyph != null) {
			sealGlyph = getGlyph(oldSealGlyph.getClass());
			if (seal != null) seal.setGlyph(sealGlyph);
		}
		if (!hasCurseGlyph()) curseInfusionBonus = false;
		updateQuickslot();
		return this;
	}

	private void restoreGlyphs(Bundle bundle) {
		glyphs.clear();
		if (bundle.contains(GLYPHS)) {
			for (Bundlable effect : bundle.getCollection(GLYPHS)) {
				if (effect instanceof Glyph && getGlyph(((Glyph) effect).getClass()) == null) {
					glyphs.add((Glyph) effect);
				}
			}
		} else {
			Glyph effect = (Glyph) bundle.get(GLYPH);
			if (effect != null) glyphs.add(effect);
		}
	}

	public Armor inscribe( Glyph gl ) {
		return inscribe(gl, 1);
	}

	public Armor inscribe(Glyph gl, int priority) {
		return inscribe(gl, priority, null);
	}

	/** priority is the capacity for this application, not a stored armor property.
	 * When a replacement choice is required, onApplied runs after the player chooses.
	 * Passing null clears every glyph without opening a selection window. */
	public Armor inscribe(Glyph gl, int priority, Callback onApplied) {
		if (priority < 1) throw new IllegalArgumentException("Glyph priority must be positive");
		if (gl != null && getGlyph(gl.getClass()) != null) {
			if (onApplied != null) onApplied.call();
			return this;
		}
		if (gl == null || glyphs.size() < priority || glyphs.size() <= 1) {
			applyGlyph(gl, glyphs.size() < priority ? -1 : 0, onApplied);
		} else {
			ArrayList<Glyph> choices = new ArrayList<>(glyphs);
			String[] names = new String[choices.size()];
			String[] descriptions = new String[choices.size()];
			for (int i = 0; i < choices.size(); i++) {
				names[i] = choices.get(i).name();
				descriptions[i] = choices.get(i).desc();
			}
			WndReplaceEffect.show(this, gl.name(), names, descriptions, index -> {
				int slot = index < glyphs.size() && glyphs.get(index) == choices.get(index)
						? index : glyphs.indexOf(choices.get(index));
				if (slot >= 0) applyGlyph(gl, slot, onApplied);
				else inscribe(gl, priority, onApplied);
			});
		}
		return this;
	}

	private void applyGlyph(Glyph gl, int slot, Callback onApplied) {
		if (gl != null && getGlyph(gl.getClass()) != null) {
			if (onApplied != null) onApplied.call();
			return;
		}
		Glyph replaced = slot >= 0 && slot < glyphs.size() ? glyphs.get(slot) : null;
		if (gl == null) glyphs.clear();
		else if (slot < 0) glyphs.add(gl);
		else glyphs.set(slot, gl);
		if (!hasCurseGlyph()) curseInfusionBonus = false;
		updateQuickslot();
		if (seal != null && (gl == null || (replaced != null && replaced == sealGlyph) || seal.getGlyph() == null)) {
			sealGlyph = gl != null && !gl.curse() ? gl : null;
			seal.setGlyph(sealGlyph);
		}
		if (gl != null && isIdentified() && Dungeon.hero != null
				&& Dungeon.hero.isAlive() && Dungeon.hero.belongings.contains(this)){
			Catalog.setSeen(gl.getClass());
		}
		if (onApplied != null) onApplied.call();
	}

	public Armor inscribe() {
		return inscribe(1);
	}

	public Armor inscribe(int priority) {
		return inscribe(priority, null);
	}

	public Armor inscribe(int priority, Callback onApplied) {
		ArrayList<Class<?>> available = new ArrayList<>();
		available.addAll(Arrays.asList(Glyph.common));
		available.addAll(Arrays.asList(Glyph.uncommon));
		available.addAll(Arrays.asList(Glyph.rare));
		available.removeAll(Arrays.asList(glyphTypes()));
		if (available.isEmpty()) {
			if (onApplied != null) onApplied.call();
			return this;
		}
		Glyph gl = Glyph.random(glyphTypes());
		if (getGlyph(gl.getClass()) != null) {
			gl = (Glyph) Reflection.newInstance(Random.element(available));
		}
		return inscribe(gl, priority, onApplied);
	}

	@SuppressWarnings("unchecked")
	public Class<? extends Glyph>[] glyphTypes() {
		Class<? extends Glyph>[] types = new Class[glyphs.size()];
		for (int i = 0; i < types.length; i++) types[i] = glyphs.get(i).getClass();
		return types;
	}

	public boolean hasGlyph(Class<? extends Glyph> type, Char owner) {
		if (owner.buff(MagicImmune.class) != null) return false;
		Glyph effect = getGlyph(type);
		boolean suppressed = effect != null && !effect.curse()
				&& owner instanceof Hero && isEquipped((Hero) owner)
				&& owner.buff(HolyWard.HolyArmBuff.class) != null
				&& ((Hero) owner).subClass != HeroSubClass.PALADIN;
		if (suppressed) return false;
		if (owner.buff(BodyForm.BodyFormBuff.class) != null
				&& owner.buff(BodyForm.BodyFormBuff.class).glyph() != null
				&& owner.buff(BodyForm.BodyFormBuff.class).glyph().getClass() == type) return true;
		return effect != null;
	}

	// General status queries also work while magic immune.
	public boolean hasGoodGlyph() {
		for (Glyph effect : glyphs) if (!effect.curse()) return true;
		return false;
	}

	public boolean hasCurseGlyph() {
		for (Glyph effect : glyphs) if (effect.curse()) return true;
		return false;
	}

	private static ItemSprite.Glowing HOLY = new ItemSprite.Glowing( 0xFFFF00 );

	@Override
	public ItemSprite.Glowing glowing() {
		if (isEquipped(Dungeon.hero) && !hasCurseGlyph() && Dungeon.hero.buff(HolyWard.HolyArmBuff.class) != null
				&& (Dungeon.hero.subClass != HeroSubClass.PALADIN || getGlyph() == null)){
			return HOLY;
		} else {
			ArrayList<ItemSprite.Glowing> glows = new ArrayList<>();
			for (Glyph effect : glyphs) {
				if (cursedKnown || !effect.curse()) glows.add(effect.glowing());
			}
			return ItemSprite.Glowing.combine(glows);
		}
	}
	
	public static abstract class Glyph implements Bundlable {
		
		public static final Class<?>[] common = new Class<?>[]{
				Obfuscation.class, Swiftness.class, Viscosity.class, Potential.class };

		public static final Class<?>[] uncommon = new Class<?>[]{
				Brimstone.class, Stone.class, Entanglement.class,
				Repulsion.class, Camouflage.class, Flow.class };

		public static final Class<?>[] rare = new Class<?>[]{
				Affection.class, AntiMagic.class, Thorns.class };

		public static final float[] typeChances = new float[]{
				50, //12.5% each
				40, //6.67% each
				10  //3.33% each
		};

		public static final Class<?>[] curses = new Class<?>[]{
				AntiEntropy.class, Corrosion.class, Displacement.class, Metabolism.class,
				Multiplicity.class, Stench.class, Overgrowth.class, Bulk.class
		};

		public static final Class<?>[] ex = new Class<?>[]{
				GoldenKing.class, LivingVines.class, Magic_Rolling.class, Magic_Steps.class, WaterMoon.class
		};

		public abstract int proc( Armor armor, Char attacker, Char defender, int damage );

		protected float procChanceMultiplier( Char defender ){
			return genericProcChanceMultiplier( defender );
		}

		public static float genericProcChanceMultiplier( Char defender ){
			float multi = RingOfArcana.enchantPowerMultiplier(defender);

			if (Dungeon.hero.alignment == defender.alignment
					&& (Dungeon.hero.buff(AuraOfProtection.AuraBuff.class) != null || Dungeon.hero.buff(com.shatteredpixel.shatteredpixeldungeon.runes.spells.AuraOfProtection.AuraBuff.class) != null)
					&& (Dungeon.level.distance(defender.pos, Dungeon.hero.pos) <= 2 || defender.buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null)){
				multi += 0.25f + 0.25f*Dungeon.hero.pointsInTalent(Talent.AURA_OF_PROTECTION);
			}

			return multi;
		}
		
		public String name() {
			if (!curse())
				return EffectText.color(Messages.get(this, "name", Messages.get(this, "glyph")), glowing());
			else
				return EffectText.color(Messages.get(this, "name", Messages.get(Item.class, "curse")), glowing());
		}
		
		public String name( String armorName ) {
			return EffectText.name(this, "name", armorName, glowing());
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
		public static Glyph random( Class<? extends Glyph> ... toIgnore ) {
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
		public static Glyph randomCommon( Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(common));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}
		
		@SuppressWarnings("unchecked")
		public static Glyph randomUncommon( Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(uncommon));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}
		
		@SuppressWarnings("unchecked")
		public static Glyph randomRare( Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(rare));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return random();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}
		
		@SuppressWarnings("unchecked")
		public static Glyph randomCurse( Class<? extends Glyph> ... toIgnore ){
			ArrayList<Class<?>> glyphs = new ArrayList<>(Arrays.asList(curses));
			glyphs.removeAll(Arrays.asList(toIgnore));
			if (glyphs.isEmpty()) {
				return randomCurse();
			} else {
				return (Glyph) Reflection.newInstance(Random.element(glyphs));
			}
		}
		
	}

	public static class PlaceHolder extends Armor {
		{
			image = ItemSpriteSheet.ARMOR_HOLDER;
		}

		public PlaceHolder() {
			super(1);
		}

		@Override
		public boolean isSimilar(Item item) {
			return item instanceof Armor && !item.isEquipped(Dungeon.hero);
		}

		@Override
		public String info() {
			return "";
		}
	}
}
