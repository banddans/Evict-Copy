package Extinction.planets;

import arc.util.Log;
import mindustry.type.Planet;
import mindustry.world.Block;
import mindustry.world.blocks.storage.CoreBlock.CoreBuild;

public abstract class ExtinctionPlanet {
    public static ExtinctionPlanet planet = new Erekir();

    public ExtinctionPlanet() {
    }

    public abstract Block getFloor();
    public abstract Block getWall();

    public abstract Planet getPlanet();

    public abstract Block  getFallenCore();
    public abstract String getStartSchematic();
    public abstract void fillStartingItems(CoreBuild core);
}