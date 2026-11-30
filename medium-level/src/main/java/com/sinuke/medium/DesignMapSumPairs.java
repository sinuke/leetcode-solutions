package com.sinuke.medium;

import java.util.HashMap;
import java.util.Map;

public class DesignMapSumPairs {

    public static class MapSum {

        private final Map<String, Integer> map;
        private final Map<String, Integer> originals;

        public MapSum() {
            map = new HashMap<>();
            originals = new HashMap<>();
        }

        public void insert(String key, int val) {
            if (originals.containsKey(key)) {
                for (int i = 0; i < key.length(); i++) {
                    String k = key.substring(0, i + 1);
                    map.put(k, map.getOrDefault(k, 0) - originals.get(key) + val);
                }
                originals.replace(key, val);
            } else {
                originals.put(key, val);
                for (int i = 0; i < key.length(); i++) {
                    String k = key.substring(0, i + 1);
                    map.put(k, map.getOrDefault(k, 0) + val);
                }
            }
        }

        public int sum(String prefix) {
            return map.getOrDefault(prefix, 0);
        }
    }

}
