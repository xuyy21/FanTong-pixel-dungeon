package com.shatteredpixel.shatteredpixeldungeon.messages;

import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;

/** Static text colors taken from an effect's glow, without animating the text. */
public class EffectText {

	public static String color(String text, ItemSprite.Glowing glow) {
		if (glow == null) return text;
		return String.format(java.util.Locale.ROOT, "<color=#%06X>%s</color>",
				glow.colors.get(0).color & 0xFFFFFF, text);
	}

	/** Color only the localized affix, leaving the item (and its other affixes) intact. */
	public static String name(Object effect, String key, String itemName, ItemSprite.Glowing glow) {
		String marker = "\u0001";
		String template = effect instanceof Class ? Messages.get((Class) effect, key, marker)
				: Messages.get(effect, key, marker);
		String[] parts = template.split(marker, -1);
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < parts.length; i++) {
			if (i > 0) result.append(itemName);
			if (!parts[i].isEmpty()) result.append(color(parts[i], glow));
		}
		return result.toString();
	}
}
