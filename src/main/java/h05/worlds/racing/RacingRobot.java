package h05.worlds.racing;

import h05.core.BaseRobot;
import fopbot.Direction;
import fopbot.RobotFamily;
import h05.core.GrippingArm;
import h05.core.Item;
import h05.worlds.racing.booster.Booster;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

public class RacingRobot extends BaseRobot implements GrippingArm {

    private BoosterListener boosterListener;

    private int frozenTurns = 0;


    public RacingRobot(int x, int y, Direction direction, RobotFamily color , BoosterListener boosterListener)
    {
        super(x, y, direction, color);
        this.boosterListener = boosterListener;
    }

    public void collect() {
        Item item = scanItemOnCurrentField();
        if (item instanceof Booster booster) {
            boosterListener.boosterCollected(this, booster);
        }
    }

    @DoNotTouch
    public boolean isFrozen() {
        return frozenTurns > 0;
    }

    @DoNotTouch
    public void freeze(int turns) {
        this.frozenTurns = turns;
    }

    @DoNotTouch
    public void tickStatus() {
        if (frozenTurns > 0) frozenTurns--;
    }
}
