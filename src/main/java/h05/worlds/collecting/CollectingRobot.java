package h05.worlds.collecting;

import fopbot.Direction;
import fopbot.World;
import h05.core.Backpack;
import h05.core.BaseRobot;
import h05.core.GrippingArm;
import h05.core.Item;
import h05.worlds.collecting.items.trash.Trash;
import h05.worlds.collecting.items.trash.types.Dangerous;
import h05.worlds.collecting.items.trash.types.Toxic;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

public class CollectingRobot extends BaseRobot implements Backpack, GrippingArm {

    /**
     * Constructs a new CollectingRobt at the specified position facing the given direction.
     * It has additional functionality: Collecting and storing.
     *
     * @param x         the initial x-coordinate of the robot
     * @param y         the initial y-coordinate of the robot
     * @param direction the initial direction the robot is facing
     */

    private Item[] backpack = new Item[0];

    public CollectingRobot(int x, int y, Direction direction) {
        super(x, y, direction);
    }

    /**
     * Extends the backpack array by the exact number of provided items.
     * The additional slots are appended to the end of the array.
     *
     * @param length used to determine how many additional slots to add to the backpack
     */
    @DoNotTouch
    private Item[] extendBackpack(Item[] backpack, int length) {
        Item[] tmp = new Item[backpack.length + length];

        //noinspection ManualArrayCopy we want to keep template code easy to understand for students
        for (int i = 0; i < backpack.length; i++) {
            tmp[i] = backpack[i];
        }

        return tmp;
    }
    @Override
    public Item[] getItems(){
        return backpack;
    }
    @Override
    public boolean removeItem(Item item){
        return false;
    }


    @Override
    public boolean addItems(Item... items) {
        if (!hasWeightCapacityFor(items)) {
            return false;
        }
        int oldLength = backpack.length;
        backpack = extendBackpack(backpack, items.length);
        for (int i = 0; i < items.length; i++) {
            backpack[oldLength + i] = items[i];
        }
        return true;
    }

    private boolean isItemSafeToPick(Item item){
        if(  !( item instanceof Trash)){
            return false;
        }
        else if(item instanceof Dangerous){
            return  ((Dangerous) item).getWarningLevel()<=1;
        }
        else{
            return true;
        }
    }

    public void collect() {
        Item itemToPick = scanItemOnCurrentField();
        if (isItemSafeToPick(itemToPick)) {
            addItems(itemToPick);
            removeItemFromWorld(itemToPick);
        }
    }

    /**
     * removes an item from the world
     *
     * @param item the item to remove
     */
    @DoNotTouch
    private void removeItemFromWorld(Item item) {
        World.getGlobalWorld().removeFieldEntity(item);
    }
}
