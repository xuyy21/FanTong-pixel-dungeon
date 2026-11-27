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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.messages.ArabicUtils;
import com.shatteredpixel.shatteredpixeldungeon.messages.Languages;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.watabou.noosa.Game;
import com.watabou.noosa.RenderedText;
import com.watabou.noosa.ui.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RenderedTextBlock extends Component {

	private int maxWidth = Integer.MAX_VALUE;
	public int nLines;

	private static final RenderedText SPACE = new RenderedText();
	private static final RenderedText NEWLINE = new RenderedText();
	
	protected String text;
	protected String[] tokens = null;
	protected ArrayList<RenderedText> words = new ArrayList<>();
	protected boolean multiline = false;

	private int size;
	private float zoom;
	private int color = -1;
	
	private int hightlightColor = Window.TITLE_COLOR;
	private boolean highlightingEnabled = true;
	private final HashMap<RenderedText, Integer> inlineColors = new HashMap<>();
	private static final Pattern COLOR_TAG = Pattern.compile(
			"</?[a-zA-Z]+(?:=#[0-9a-fA-F]{6})?>");

	private static Integer namedColor(String name) {
		switch (name) {
			case "red": return 0xFF0000;
			case "green": return 0x00FF00;
			case "blue": return 0x0000FF;
			case "yellow": return 0xFFFF00;
			case "cyan": return 0x00FFFF;
			case "magenta": return 0xFF00FF;
			case "white": return 0xFFFFFF;
			case "black": return 0x000000;
			case "gray": case "grey": return 0x808080;
			case "orange": return 0xFFA500;
			case "purple": return 0x800080;
			case "pink": return 0xFFC0CB;
			default: return null;
		}
	}

	private static Integer tagColor(String tag) {
		String name = tag.substring(1, tag.length()-1).toLowerCase(Locale.ROOT);
		if (name.matches("color=#[0-9a-f]{6}")) {
			return Integer.parseInt(name.substring(7), 16);
		}
		return namedColor(name);
	}

	// Keep tags intact even on platforms which split Asian text into individual characters.
	private String[] splitColorTags(String input, boolean platformSplit) {
		ArrayList<String> result = new ArrayList<>();
		Matcher matcher = COLOR_TAG.matcher(input);
		int start = 0;
		while (matcher.find()) {
			String tag = matcher.group();
			String name = tag.substring(2, tag.length()-1).toLowerCase(Locale.ROOT);
			boolean closing = tag.startsWith("</");
			if (closing ? !(name.equals("color") || namedColor(name) != null) : tagColor(tag) == null) continue;
			addTextTokens(result, input.substring(start, matcher.start()), platformSplit);
			result.add(tag);
			start = matcher.end();
		}
		addTextTokens(result, input.substring(start), platformSplit);
		return result.toArray(new String[0]);
	}

	private void addTextTokens(ArrayList<String> result, String input, boolean platformSplit) {
		if (input.isEmpty()) return;
		if (platformSplit) {
			for (String token : Game.platform.splitforTextBlock(input, multiline)) {
				if (!token.isEmpty()) result.add(token);
			}
		} else {
			result.add(input);
		}
	}

	public static final int LEFT_ALIGN = 1;
	public static final int CENTER_ALIGN = 2;
	public static final int RIGHT_ALIGN = 3;

	private int alignment = LEFT_ALIGN;

	//set when Arabic characters are detected
	public boolean rightToLeft = false;

	public RenderedTextBlock(int size) {
		this.size = size;
	}

	public RenderedTextBlock(String text, int size){
		this.size = size;
		text(text);
	}

	public void text(String text){
		//we persist the text here before editing it for displaying
		this.text = text;

		//if text contains Arabic characters, we need to perform various conversions on it
		if (text != null && ArabicUtils.containsARChars(text)) {
			rightToLeft = true;
			text = ArabicUtils.convertTextBlockForDisplay(text);
		} else {
			rightToLeft = false;
		}

		if (text != null && !text.equals("")) {

			//if we're RTL we have to split on words because of word reversing
			tokens = Game.platform.splitforTextBlock(text, multiline || rightToLeft);
			
			build();
		}
	}

	//for manual text block splitting, a space between each word is assumed
	public void tokens(String... words){
		StringBuilder fullText = new StringBuilder();
		ArrayList<String> parts = new ArrayList<>();
		for (String word : words) {
			fullText.append(word);
			for (String part : splitColorTags(word, false)) parts.add(part);
		}
		text = fullText.toString();

		tokens = parts.toArray(new String[0]);
		build();
	}

	public void text(String text, int maxWidth){
		this.maxWidth = maxWidth;
		multiline = true;
		text(text);
	}

	public String text(){
		return text;
	}

	public void maxWidth(int maxWidth){
		if (this.maxWidth != maxWidth){
			this.maxWidth = maxWidth;
			multiline = true;
			text(text);
		}
	}

	public int maxWidth(){
		return maxWidth;
	}

	private synchronized void build(){
		if (tokens == null) return;
		
		clear();
		words = new ArrayList<>();
		inlineColors.clear();
		ArrayList<String> colorTags = new ArrayList<>();
		ArrayList<Integer> colorStack = new ArrayList<>();
		boolean highlighting = false;
		for (String str : tokens){
			// Explicit colors also apply to titles which disable '_' / '**' highlighting.
			if (COLOR_TAG.matcher(str).matches()) {
				Integer tagColor = tagColor(str);
				if (tagColor != null) {
					String name = str.substring(1, str.length()-1).toLowerCase(Locale.ROOT);
					colorTags.add(name.startsWith("color=") ? "color" : name);
					colorStack.add(tagColor);
					continue;
				} else if (str.startsWith("</") && !colorTags.isEmpty()
						&& colorTags.get(colorTags.size()-1).equals(str.substring(2, str.length()-1).toLowerCase(Locale.ROOT))) {
					colorTags.remove(colorTags.size()-1);
					colorStack.remove(colorStack.size()-1);
					continue;
				}
			}

			//if highlighting is enabled, '_' or '**' is used to toggle highlighting on or off
			// the actual symbols are not rendered
			if ((str.equals("_") || str.equals("**")) && highlightingEnabled){
				highlighting = !highlighting;
			} else if (str.equals("\n")){
				words.add(NEWLINE);
			} else if (str.equals(" ")){
				words.add(SPACE);
			} else {
				RenderedText word = new RenderedText(str, size, ArabicUtils.containsARChars(str));
				
				if (!colorStack.isEmpty()) {
					int inlineColor = colorStack.get(colorStack.size()-1);
					inlineColors.put(word, inlineColor);
					word.hardlight(inlineColor);
				} else if (highlighting) word.hardlight(hightlightColor);
				else if (color != -1) word.hardlight(color);
				word.scale.set(zoom);
				
				words.add(word);
				add(word);
				
				if (height < word.height()) height = word.height();
			}
		}
		layout();
	}

	public synchronized void zoom(float zoom){
		this.zoom = zoom;
		for (RenderedText word : words) {
			if (word != null) word.scale.set(zoom);
		}
		layout();
	}

	public synchronized void hardlight(int color){
		this.color = color;
		for (RenderedText word : words) {
			if (word != null) word.hardlight(inlineColors.containsKey(word) ? inlineColors.get(word) : color);
		}
	}
	
	public synchronized void resetColor(){
		this.color = -1;
		for (RenderedText word : words) {
			if (word != null) {
				if (inlineColors.containsKey(word)) word.hardlight(inlineColors.get(word));
				else word.resetColor();
			}
		}
	}
	
	public synchronized void alpha(float value){
		for (RenderedText word : words) {
			if (word != null) word.alpha( value );
		}
	}
	
	public synchronized void setHightlighting(boolean enabled){
		setHightlighting(enabled, Window.TITLE_COLOR);
	}
	
	public synchronized void setHightlighting(boolean enabled, int color){
		if (enabled != highlightingEnabled || color != hightlightColor) {
			hightlightColor = color;
			highlightingEnabled = enabled;
			build();
		}
	}

	public synchronized void invert(){
		if (words != null) {
			for (RenderedText word : words) {
				if (word != null) {
					word.ra = 0.77f;
					word.ga = 0.73f;
					word.ba = 0.62f;
					word.rm = -0.77f;
					word.gm = -0.73f;
					word.bm = -0.62f;
				}
			}
		}
	}

	public synchronized void align(int align){
		alignment = align;
		layout();
	}

	@Override
	protected synchronized void layout() {
		super.layout();
		float x = this.x;
		float y = this.y;
		float height = 0;
		nLines = 1;

		ArrayList<ArrayList<RenderedText>> lines = new ArrayList<>();
		ArrayList<RenderedText> curLine = new ArrayList<>();
		lines.add(curLine);

		width = 0;
		for (int i = 0; i < words.size(); i++){
			RenderedText word = words.get(i);
			if (word == SPACE){
				x += 1.667f;
			} else if (word == NEWLINE) {
				//newline
				y += height+2f;
				x = this.x;
				nLines++;
				curLine = new ArrayList<>();
				lines.add(curLine);
			} else {
				if (word.height() > height) height = word.height();

				float fullWidth = word.width();
				int j = i+1;

				//this is so that words split only by highlighting are still grouped in layout
				//Chinese/Japanese always render every character separately without spaces however
				while (Messages.lang() != Languages.CHI_SMPL && Messages.lang() != Languages.CHI_TRAD
						&& Messages.lang() != Languages.JAPANESE
						&& j < words.size() && words.get(j) != SPACE && words.get(j) != NEWLINE){
					fullWidth += words.get(j).width() - 0.667f;
					j++;
				}

				if ((x - this.x) + fullWidth - 0.001f > maxWidth && !curLine.isEmpty()){
					y += height+2f;
					x = this.x;
					nLines++;
					curLine = new ArrayList<>();
					lines.add(curLine);
				}

				word.x = x;
				word.y = y;
				PixelScene.align(word);
				x += word.width();
				curLine.add(word);

				if ((x - this.x) > width) width = (x - this.x);
				
				//Note that spacing currently doesn't factor in halfwidth and fullwidth characters
				//(e.g. Ideographic full stop)
				x -= 0.667f;

			}
		}
		this.height = (y - this.y) + height;

		if (alignment != LEFT_ALIGN){
			for (ArrayList<RenderedText> line : lines){
				if (line.size() == 0) continue;
				float lineWidth = line.get(line.size()-1).width() + line.get(line.size()-1).x - this.x;
				if (alignment == CENTER_ALIGN){
					for (RenderedText text : line){
						text.x += (width() - lineWidth)/2f;
						PixelScene.align(text);
					}
				} else if (alignment == RIGHT_ALIGN) {
					for (RenderedText text : line){
						text.x += width() - lineWidth;
						PixelScene.align(text);
					}
				}
			}
		}

		if (rightToLeft){
			for (ArrayList<RenderedText> line : lines) {
				for (RenderedText text : line) {
					float ofs = text.x - this.x;
					text.x = this.x + this.width() - ofs - text.width();
					PixelScene.align(text);
				}
			}
		}
	}
}
