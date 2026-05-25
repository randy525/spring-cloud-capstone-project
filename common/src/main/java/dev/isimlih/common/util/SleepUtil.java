package dev.isimlih.common.util;

import java.util.Random;

public class SleepUtil {

    private static final Random random = new Random();

    private SleepUtil() {}

    public static void randomSleep(long ms, int probability) {
        boolean shouldSleep = Math.abs(random.nextInt()) % 100 < probability;
        if (shouldSleep) {
            sleep(ms);
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            // ignore
        }
    }

}
