package com.sinuke.medium;

import java.util.HashMap;
import java.util.Map;

public class DesignAuthenticationManager {

    public static class AuthenticationManager {

        private final Map<String, Token> map;
        private final int ttl;

        public AuthenticationManager(int timeToLive) {
            ttl = timeToLive;
            map = new HashMap<>();
        }

        public void generate(String tokenId, int currentTime) {
            var t = new Token();
            t.id = tokenId;
            t.startTime = currentTime;
            t.endTime = currentTime + ttl;

            map.put(t.id, t);
        }

        public void renew(String tokenId, int currentTime) {
            if (map.containsKey(tokenId)) {
                var t = map.get(tokenId);
                if (t.endTime > currentTime) {
                    t.startTime = currentTime;
                    t.endTime = currentTime + ttl;
                }
            }
        }

        public int countUnexpiredTokens(int currentTime) {
            long cnt = map.entrySet().stream()
                    .filter(e -> e.getValue().endTime > currentTime)
                    .count();
            return Math.toIntExact(cnt);
        }

        private static class Token {
            String id;
            int startTime;
            int endTime;
        }
    }

}
