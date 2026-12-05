package h05.worlds.racing;

import h05.worlds.racing.booster.Booster;

public interface BoosterListener {
    void boosterCollected(RacingRobot robot, Booster booster);
}
