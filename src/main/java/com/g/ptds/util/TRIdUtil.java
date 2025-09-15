
package com.g.ptds.util;

import java.util.concurrent.ThreadLocalRandom;

public final class TRIdUtil {
    private static final ThreadLocalRandom R = ThreadLocalRandom.current();
    private TRIdUtil() {}


    public static String randomTckn() {
        int[] d = new int[11];

        d[0] = R.nextInt(1, 10);
        for (int i = 1; i < 9; i++) d[i] = R.nextInt(0, 10);

        int oddSum  = d[0] + d[2] + d[4] + d[6] + d[8];
        int evenSum = d[1] + d[3] + d[5] + d[7];

        d[9]  = ((oddSum * 7) - evenSum) % 10;
        int sum10 = 0;
        for (int i = 0; i < 10; i++) sum10 += d[i];
        d[10] = sum10 % 10;

        StringBuilder sb = new StringBuilder(11);
        for (int i = 0; i < 11; i++) sb.append(d[i]);
        return sb.toString();
    }


    public static String randomPhone11() {
        StringBuilder sb = new StringBuilder(11);
        sb.append('0');
        sb.append('5');
        sb.append(R.nextInt(0,10));
        sb.append(R.nextInt(0,10));
        for (int i = 0; i < 7; i++) sb.append(R.nextInt(0,10));
        return sb.toString();
    }
}
