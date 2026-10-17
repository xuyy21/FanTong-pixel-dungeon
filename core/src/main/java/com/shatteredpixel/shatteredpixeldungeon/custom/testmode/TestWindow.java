/* SPDX-License-Identifier: GPL-3.0-or-later
 * Adapted from showerrr/statistical-shattered-pixel-dungeon, commit 04155450f8bd4cd3b6b3988fea41b344b6855c73.
 * See docs/test-mode-tools.md for provenance and local adaptations.
 */
package com.shatteredpixel.shatteredpixeldungeon.custom.testmode;

import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.Game;
import com.watabou.utils.PlatformSupport;
import com.watabou.utils.RectF;

/** Keep the imported settings panels within the available portrait/landscape display. */
public class TestWindow extends Window {
    @Override public void resize(int width, int height) {
        RectF insets = Game.platform.getSafeInsets(PlatformSupport.INSET_BLK);
        float availableWidth = Game.width - insets.left - insets.right - 8;
        float availableHeight = Game.height - insets.top - insets.bottom - 8;
        float fit = Math.min(availableWidth / (width + chrome.marginHor()),
                availableHeight / (height + chrome.marginVer()));
        camera.zoom = Math.min(PixelScene.defaultZoom, Math.max(1, (int) fit));
        super.resize(width, height);
    }
}
