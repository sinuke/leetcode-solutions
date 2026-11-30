package com.sinuke.medium;

import java.util.HashMap;
import java.util.Map;

public class DesignApplyDiscountEveryNOrders {

    public static class Cashier {

        private final int n;
        private final double discount;
        private final Map<Integer, Integer> p;

        private int cnt;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = (double) (100 - discount) / 100;
            this.p = new HashMap<>(products.length);
            this.cnt = 0;

            for (int i = 0; i < products.length; i++) {
                this.p.put(products[i], prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            int bill = 0;
            for (int i = 0; i < product.length; i++) {
                bill += p.get(product[i]) * amount[i];
            }
            cnt++;
            return (cnt % n == 0) ? bill * discount : bill;
        }
    }

}
