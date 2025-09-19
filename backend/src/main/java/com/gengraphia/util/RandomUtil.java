package com.gengraphia.util;

import java.util.Random;

public class RandomUtil {
    public static String sampleId(Random rnd, int idx){
        return "n" + idx + "-" + Math.abs(rnd.nextInt()%1000);
    }
}
