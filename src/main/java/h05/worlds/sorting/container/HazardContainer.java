package h05.worlds.sorting.container;

import h05.worlds.collecting.items.trash.Trash;
import h05.worlds.collecting.items.trash.types.Dangerous;
import h05.worlds.collecting.items.trash.types.Recyclable;
import h05.worlds.collecting.items.trash.types.RecyclingType;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * A specialized container designed specifically for hazardous or dangerous waste materials.
 */
public class HazardContainer extends TrashStorage {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    @DoNotTouch
    public HazardContainer(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean accepts(Trash trash) {
        if  ( trash instanceof Dangerous ){
            return true;
        }
        else{
            return  false;
        }
    }

    /**
     * Returns the specific family type for this container.
     *
     * @return {@link StorageFamily#HAZARD_CONTAINER}
     */
    @DoNotTouch
    @Override
    public StorageFamily getFamily() {
        return StorageFamily.HAZARD_CONTAINER;
    }
}
