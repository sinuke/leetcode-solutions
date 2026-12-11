package com.sinuke.medium;

public class DesignWalkingRobotSimulationII {

    public static class Robot {

        private final int w;
        private final int h;
        private int x = 0;
        private int y = 0;
        private int d = 0;
        private final Direction[] directions;

        public Robot(int width, int height) {
            w = width;
            h = height;
            directions = new Direction[4];
            directions[0] = new Direction(1, 0, "East");
            directions[1] = new Direction(0, 1, "North");
            directions[2] = new Direction(-1, 0, "West");
            directions[3] = new Direction(0, -1, "South");
        }

        public void step(int num) {
            int original = num;
            num %= 2 * w + 2 * h - 4;

            while (num > 0) {
                int nx = directions[d].x + x;
                int ny = directions[d].y + y;
                if (nx >= w || nx < 0 || ny >= h || ny < 0) {
                    d++;
                    if (d == 4) d = 0;
                } else {
                    x = nx;
                    y = ny;
                    num--;
                }
            }

            if (num == 0 && original > 0 && x == 0 && y == 0) d = 3;
        }

        public int[] getPos() {
            return new int[] {x, y};
        }

        public String getDir() {
            return directions[d].name;
        }

        private record Direction(int x, int y, String name) {}

    }

}
