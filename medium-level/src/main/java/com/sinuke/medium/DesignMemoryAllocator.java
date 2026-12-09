package com.sinuke.medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DesignMemoryAllocator {

    public static class Allocator {

        private final int[][] m;
        private final Map<Integer, List<Integer>> map;

        public Allocator(int n) {
            m = new int[n][2];

            for (int i = 0; i < m.length; i++) m[i][1] = m.length - i;

            map = new HashMap<>(n);
        }

        public int allocate(int size, int mID) {
            int start = -1, i = 0;
            while (i < m.length && start == -1) {
                if (m[i][0] == 0 && m[i][1] >= size) {
                    start = i;

                    map.putIfAbsent(mID, new ArrayList<>());
                    var lst = map.get(mID);
                    for (int j = 0; j < size; j++) {
                        m[start + j][0] = mID;
                        m[start + j][1] = 0;
                        lst.add(start + j);
                    }
                }
                i++;
            }

            return start;
        }

        public int freeMemory(int mID) {
            var lst = map.remove(mID);
            if (lst == null) return 0;

            for (int i : lst) m[i][0] = 0;

            for (int i = m.length - 1; i >= 0; i--) {
                if (m[i][0] != 0) m[i][1] = 0;
                else m[i][1] = (i < m.length - 1 ? m[i + 1][1] : 0) + 1;
            }

            return lst.size();
        }

    }

}
