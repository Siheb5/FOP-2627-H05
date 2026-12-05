package h05.worlds.collecting.items.trash;

import h05.worlds.collecting.items.trash.types.Recyclable;
import h05.worlds.collecting.items.trash.types.RecyclingType;
import h05.worlds.collecting.items.trash.types.Toxic;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

public class OldBattery extends Trash implements Recyclable, Toxic {

    /**
     * Constructs a new {@code FieldEntity} at the specified (x, y) coordinates.
     *
     * @param x the initial x-coordinate of this entity
     * @param y the initial y-coordinate of this entity
     */
    @DoNotTouch
    public OldBattery(int x, int y) {
        super(x, y);
    }

    @Override
    public int getWeight(){
        return 2;
    }
    @Override
    public RecyclingType getRecyclingType() {
        return RecyclingType.BATTERY;
    }
    @Override
    public int getWarningLevel(){
        return 1;
    }
    @Override
    public String warning(){
        return "Could leak acid!";
    }
}
