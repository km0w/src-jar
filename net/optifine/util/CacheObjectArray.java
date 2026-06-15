/*
 * Decompiled with CFR 0.152.
 */
package net.optifine.util;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import net.minecraft.block.state.IBlockState;
import net.minecraft.src.Config;

public class CacheObjectArray {
    private static ArrayDeque<int[]> arrays = new ArrayDeque();
    private static int maxCacheSize = 10;

    private static synchronized int[] allocateArray(int size) {
        int[] aint = arrays.pollLast();
        if (aint == null || aint.length < size) {
            aint = new int[size];
        }
        return aint;
    }

    public static synchronized void freeArray(int[] ints) {
        if (arrays.size() < maxCacheSize) {
            arrays.add(ints);
        }
    }

    public static void main(String[] args2) throws Exception {
        int i2 = 4096;
        int j = 500000;
        CacheObjectArray.testNew(i2, j);
        CacheObjectArray.testClone(i2, j);
        CacheObjectArray.testNewObj(i2, j);
        CacheObjectArray.testCloneObj(i2, j);
        CacheObjectArray.testNewObjDyn(IBlockState.class, i2, j);
        long k = CacheObjectArray.testNew(i2, j);
        long l = CacheObjectArray.testClone(i2, j);
        long i1 = CacheObjectArray.testNewObj(i2, j);
        long j1 = CacheObjectArray.testCloneObj(i2, j);
        long k1 = CacheObjectArray.testNewObjDyn(IBlockState.class, i2, j);
        Config.dbg("New: " + k);
        Config.dbg("Clone: " + l);
        Config.dbg("NewObj: " + i1);
        Config.dbg("CloneObj: " + j1);
        Config.dbg("NewObjDyn: " + k1);
    }

    private static long testClone(int size, int count2) {
        long i2 = System.currentTimeMillis();
        int[] aint = new int[size];
        for (int j = 0; j < count2; ++j) {
            int[] nArray = (int[])aint.clone();
        }
        long k = System.currentTimeMillis();
        return k - i2;
    }

    private static long testNew(int size, int count2) {
        long i2 = System.currentTimeMillis();
        for (int j = 0; j < count2; ++j) {
            int[] nArray = (int[])Array.newInstance(Integer.TYPE, size);
        }
        long k = System.currentTimeMillis();
        return k - i2;
    }

    private static long testCloneObj(int size, int count2) {
        long i2 = System.currentTimeMillis();
        IBlockState[] aiblockstate = new IBlockState[size];
        for (int j = 0; j < count2; ++j) {
            IBlockState[] iBlockStateArray = (IBlockState[])aiblockstate.clone();
        }
        long k = System.currentTimeMillis();
        return k - i2;
    }

    private static long testNewObj(int size, int count2) {
        long i2 = System.currentTimeMillis();
        for (int j = 0; j < count2; ++j) {
            IBlockState[] iBlockStateArray = new IBlockState[size];
        }
        long k = System.currentTimeMillis();
        return k - i2;
    }

    private static long testNewObjDyn(Class cls, int size, int count2) {
        long i2 = System.currentTimeMillis();
        for (int j = 0; j < count2; ++j) {
            Object[] objectArray = (Object[])Array.newInstance(cls, size);
        }
        long k = System.currentTimeMillis();
        return k - i2;
    }
}

