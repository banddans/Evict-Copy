package Extinction.planets;

import mindustry.content.Blocks;
import mindustry.content.Items;
import mindustry.content.Planets;
import mindustry.type.Planet;
import mindustry.world.Block;
import mindustry.world.blocks.storage.CoreBlock.CoreBuild;

public final class Erekir extends ExtinctionPlanet {
    public Erekir() {
        super();
    }

    @Override public Block getFloor() { return Blocks.crystallineStone; }
    @Override public Block getWall() { return Blocks.crystallineStoneWall; }

    @Override public Planet getPlanet() { return Planets.erekir; }

    @Override public Block getFallenCore() { return Blocks.coreBastion; }    
    @Override public String getStartSchematic() { return "bXNjaAF4nGNgZWBlYeBKzs8rSc0r8U0sYGCqrmVgy0lMSs0pZmCKjmVgyUvMTWVgd84sSUxJzWHgTkktTi7KLCjJzM9jYGBk4EnOL0rVTYbKgkQYmICQAQAUXRYu"; } // ? add a starting base for erekir too?
    @Override public void fillStartingItems(CoreBuild core) {
        core.items.add(Items.beryllium, 1100);
        core.items.add(Items.graphite, 410);
        core.items.add(Items.silicon, 410);
        core.items.add(Items.tungsten, 200);
    }
}
