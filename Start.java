/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Arrays;
import net.minecraft.client.main.Main;

public class Start {
    public static void main(String[] args2) {
        String os = System.getProperty("os.name").toLowerCase();
        String nativesDir = os.contains("win") ? "natives/windows" : "natives/linux";
        System.setProperty("org.lwjgl.librarypath", new File(nativesDir).getAbsolutePath());
        System.setProperty("java.library.path", new File(nativesDir).getAbsolutePath());
        Main.main(Start.concat(new String[]{"--version", "GradleMCP", "--accessToken", "0", "--assetsDir", "assets", "--assetIndex", "1.8", "--userProperties", "{}"}, args2));
    }

    public static <T> T[] concat(T[] first2, T[] second2) {
        T[] result2 = Arrays.copyOf(first2, first2.length + second2.length);
        System.arraycopy(second2, 0, result2, first2.length, second2.length);
        return result2;
    }
}

