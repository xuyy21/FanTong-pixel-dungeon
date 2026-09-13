package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.sewerboss;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.RatKingBoss;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.RatKing;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.RatKingRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.Carpet;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

public class RatBossRoom extends StandardRoom {
    @Override
    public boolean canPlaceWater(Point p) {
        return false;
    }

    @Override
    public boolean canPlaceGrass(Point p) {
        return false;
    }

    @Override
    public boolean canPlaceTrap(Point p) {
        return false;
    }

    //force internal size to 5x5 for consistency of layout
    @Override
    public int minWidth() { return 7; }
    public int maxWidth() { return 7; }
    public int minHeight() { return 7; }
    public int maxHeight() { return 7; }

    public void paint(Level level ) {

        Painter.fill( level, this, Terrain.WALL );
        Painter.fill( level, this, 1, Terrain.EMPTY );
        Painter.fill( level, this, 2, Terrain.EMPTY_SP );

        int center = level.pointToCell(center());
        int w = level.width();

        int[] statuePositions = new int[]{
                center - 2 - 2*w,
                center - 2*w,
                center + 2 - 2*w,
                center + 2,
                center + 2 + 2*w,
                center + 2*w,
                center - 2 + 2*w,
                center -2,
        };

        for (Door door : connected.values()) {
            door.set( Door.Type.REGULAR );
            int dir = level.pointToCell(door);
            for (int cell : statuePositions){
                if (level.distance(dir, cell) >= 2) {
                    Painter.set(level, cell, Terrain.CUSTOM_DECO);
                }
            }
//            Point dir;
//            if (door.x == left){
//                dir = new Point(1, 0);
//            } else if (door.y == top){
//                dir = new Point(0, 1);
//            } else if (door.x == right){
//                dir = new Point(-1, 0);
//            } else {
//                dir = new Point(0, -1);
//            }
//
//            Point curr = new Point(door);
//            do {
//                Painter.set(level, curr, Terrain.EMPTY_SP);
//                curr.x += dir.x;
//                curr.y += dir.y;
//            } while (level.map[level.pointToCell(curr)] == Terrain.WALL);
        }

        Carpet c = new Carpet();
        c.setRect(left+2, top+2, width()-4, height()-4);
        level.customTiles.add(c);

        RatKingRoom.RatKingRoomDeco deco = new RatKingRoom.RatKingRoomDeco();
        deco.setRect(left+1, top+1, width()-2, height()-2);
        level.customTiles.add(deco);

        RatKingRoom.RatKingStatues statues = new RatKingRoom.RatKingStatues();
        statues.setRect(left+1, top, width()-2, height());
        level.customTerrain.add(statues);

        RatKingRoom.StatueOverhang overhang = new RatKingRoom.StatueOverhang();
        overhang.setRect(left+1, top, width()-2, height());
        level.customWalls.add(overhang);

        RatKingBoss boss = new RatKingBoss();
        boss.pos = level.pointToCell(center());
        level.mobs.add( boss );
    }


}
