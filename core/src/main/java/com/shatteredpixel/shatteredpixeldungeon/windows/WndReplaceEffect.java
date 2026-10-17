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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.itemsprites.ItemSprite;
import com.watabou.noosa.Game;

import java.util.ArrayList;

/** Selects exactly one existing enchantment or glyph to replace. */
public class WndReplaceEffect extends WndOptions {

	public interface Listener {
		void onSelect(int index);
	}

	// Retain the pending choice across PixelScene.saveWindows/restoreWindows.
	private static final ArrayList<Request> pending = new ArrayList<>();
	private static int restoreIndex;
	private static volatile boolean choosing;
	private final Request request;

	public static boolean choosing() {
		return choosing;
	}

	public WndReplaceEffect() {
		this(nextRequest());
	}

	public static synchronized void show(Item item, String incomingName, String[] names,
	                                     String[] descriptions, Listener listener) {
		choose(item, Messages.get(WndReplaceEffect.class, "prompt", incomingName), names, descriptions, listener);
	}

	public static synchronized void choose(Item item, String prompt, String[] names,
	                                       String[] descriptions, Listener listener) {
		Request request = new Request(item, prompt, names, descriptions, listener);
		pending.add(request);
		restoreIndex = 0;
		choosing = true;
		// Enchantments can also be granted by traps on the actor thread.
		Game.runOnRenderThread(() -> GameScene.show(new WndReplaceEffect(request)));
	}

	private static synchronized Request nextRequest() {
		return pending.get(restoreIndex++ % pending.size());
	}

	private WndReplaceEffect(Request request) {
		super(new ItemSprite(request.item), Messages.titleCase(request.item.name()),
				request.prompt, request.names);
		this.request = request;
	}

	@Override
	protected void onSelect(int index) {
		complete(request, index);
	}

	private static synchronized void complete(Request request, int index) {
		if (!pending.remove(request)) return;
		restoreIndex = 0;
		try {
			request.listener.onSelect(index);
		} finally {
			choosing = !pending.isEmpty();
		}
	}

	@Override
	protected boolean hasInfo(int index) {
		return true;
	}

	@Override
	protected void onInfo(int index) {
		GameScene.show(new WndMessage(request.descriptions[index]));
	}

	@Override
	public void onBackPressed() {
		// The applying item may already have been consumed by its caller.
	}

	private static class Request {
		final Item item;
		final String prompt;
		final String[] names, descriptions;
		final Listener listener;

		Request(Item item, String prompt, String[] names, String[] descriptions, Listener listener) {
			this.item = item;
			this.prompt = prompt;
			this.names = names;
			this.descriptions = descriptions;
			this.listener = listener;
		}
	}
}
