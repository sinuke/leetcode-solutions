package com.sinuke.medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DesignSnapshotArray {

    public static class SnapshotArray {

        private final Map<Integer, Snapshot> map;
        private int id;

        public SnapshotArray(int length) {
            this.map = new HashMap<>(length);
        }

        public void set(int index, int val) {
            map.putIfAbsent(index, new Snapshot());
            var s = map.get(index);

            if (s.values.containsKey(id)) s.values.replace(id, val);
            else {
                s.ids.add(id);
                s.values.put(id, val);
            }
        }

        public int snap() {
            id++;
            return id - 1;
        }

        public int get(int index, int snap_id) {
            if (map.containsKey(index)) {
                var s = map.get(index);
                int i = s.getLowerId(snap_id);
                if (i >= 0 && i < s.ids.size()) return s.values.getOrDefault(s.ids.get(i), 0);
                return 0;
            } else return 0;
        }

        private static class Snapshot {
            List<Integer> ids = new ArrayList<>();
            Map<Integer, Integer> values = new HashMap<>();

            public int getLowerId(int id) {
                int l = 0, r = ids.size() - 1, result = -1;
                while (l <= r) {
                    int m = (l + r) >>> 1;
                    if (ids.get(m) <= id) {
                        result = m;
                        l = m + 1;
                    } else r = m - 1;
                }
                return result;
            }
        }

    }

}
