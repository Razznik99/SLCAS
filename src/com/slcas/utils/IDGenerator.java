package com.slcas.utils;

import java.util.Random;

/**
 * Requirement 2: IDGenerator for unique item IDs
 */
public class IDGenerator {
    private static final String PREFIX = "ITEM-";
    private static final Random random = new Random();

    public static String generateID() {
        return PREFIX + (1000 + random.nextInt(9000));
    }
}
