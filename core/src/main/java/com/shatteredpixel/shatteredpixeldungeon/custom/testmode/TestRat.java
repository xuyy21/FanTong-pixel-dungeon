/* SPDX-License-Identifier: GPL-3.0-or-later
 * Adapted from showerrr/statistical-shattered-pixel-dungeon, commit 04155450f8bd4cd3b6b3988fea41b344b6855c73.
 * See docs/test-mode-tools.md for provenance and local adaptations.
 */
package com.shatteredpixel.shatteredpixeldungeon.custom.testmode;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Rat;

public class TestRat extends Rat {
    {
        baseSpeed = 0.0001f;
        HT = HP = 2000000;
    }
}
