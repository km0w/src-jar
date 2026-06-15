/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import net.ccbluex.avocado.ui.client.Contributor;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0003"}, d2={"CONTRIBUTORS", "", "Lnet/ccbluex/avocado/ui/client/Contributor;", "Avocado"})
public final class GuiContributorsKt {
    @NotNull
    private static final List<Contributor> CONTRIBUTORS;

    public static final /* synthetic */ List access$getCONTRIBUTORS$p() {
        return CONTRIBUTORS;
    }

    static {
        Contributor[] contributorArray = new Contributor[2];
        String[] stringArray = new String[]{"Founded LiquidBounce", "Core architecture", "Module system", "Event system"};
        contributorArray[0] = new Contributor("CCBlueX", "Original Author", CollectionsKt.listOf(stringArray));
        stringArray = new String[]{"Module development", "Avocado refactor", "New features"};
        contributorArray[1] = new Contributor("BPM", "Developer", CollectionsKt.listOf(stringArray));
        CONTRIBUTORS = CollectionsKt.listOf(contributorArray);
    }
}

