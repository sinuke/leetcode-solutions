package com.sinuke.medium;

import java.util.ArrayDeque;
import java.util.Deque;

public class DesignOnlineStockSpan {

    public static class StockSpanner {

        private final Deque<Value> stack;

        public StockSpanner() {
            stack = new ArrayDeque<>();
        }

        // 26 ms - 90%
        public int next(int price) {
            int cnt = 1;
            while (!stack.isEmpty() && stack.peek().price <= price) {
                var val = stack.pop();
                cnt += val.days;
            }
            stack.push(new Value(price, cnt));
            return cnt;
        }

        // 1648 ms - 5%
        // public int next2(int price) {
        //     int cnt = 0;
        //     stack.push(price);
        //     var iter = stack.iterator();
        //     while (iter.hasNext() && iter.next() <= price) {
        //         cnt++;
        //     }
        //     return cnt;
        // }

        private record Value(int price, int days) {}
    }

}
