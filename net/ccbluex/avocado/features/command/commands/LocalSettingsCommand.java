/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import net.ccbluex.avocado.config.SettingsUtils;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.Sys;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\r\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u000fJ!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/features/command/commands/LocalSettingsCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "loadSettings", "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSettings", "deleteSettings", "listSettings", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openSettingsFolder", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLocalSettingsCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSettingsCommand.kt\nnet/ccbluex/avocado/features/command/commands/LocalSettingsCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,193:1\n774#2:194\n865#2,2:195\n774#2:201\n865#2,2:202\n774#2:204\n865#2,2:205\n11165#3:197\n11500#3,3:198\n*S KotlinDebug\n*F\n+ 1 LocalSettingsCommand.kt\nnet/ccbluex/avocado/features/command/commands/LocalSettingsCommand\n*L\n164#1:194\n164#1:195,2\n170#1:201\n170#1:202,2\n179#1:204\n179#1:205,2\n170#1:197\n170#1:198,3\n*E\n"})
public final class LocalSettingsCommand
extends Command {
    @NotNull
    public static final LocalSettingsCommand INSTANCE = new LocalSettingsCommand();

    private LocalSettingsCommand() {
        String[] stringArray = new String[]{"localsetting", "localconfig"};
        super("localsettings", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        if (args2.length <= 1) {
            this.chatSyntax(usedAlias + " <load/save/list/delete/folder>");
            return;
        }
        BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(args2, usedAlias, null){
            int label;
            final /* synthetic */ String[] $args;
            final /* synthetic */ String $usedAlias;
            {
                this.$args = $args;
                this.$usedAlias = $usedAlias;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object var1_1) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 3, null);
    }

    private final Object loadSettings(String[] args2, Continuation<? super Unit> $completion) {
        Object object = BuildersKt.withContext(Dispatchers.getIO(), (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(args2, null){
            int label;
            final /* synthetic */ String[] $args;
            {
                this.$args = $args;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        if (this.$args.length <= 2) {
                            String string = this.$args[0].toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                            LocalSettingsCommand.access$chatSyntax(LocalSettingsCommand.INSTANCE, string + " load <name>");
                            return Unit.INSTANCE;
                        }
                        File settingsFile = new File(FileManager.INSTANCE.getSettingsDir(), this.$args[2] + ".txt");
                        if (!settingsFile.exists()) {
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a7cSettings file does not exist! \u00a7e(Ensure its .txt)");
                            return Unit.INSTANCE;
                        }
                        try {
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a79Loading settings...");
                            String settings2 = FilesKt.readText$default(settingsFile, null, 1, null);
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a79Set settings...");
                            SettingsUtils.INSTANCE.applyScript(settings2);
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a76Settings applied successfully.");
                            HUD.INSTANCE.addNotification(Notification.Companion.informative$default(Notification.Companion, "Local Settings Command", "Updated Settings", 0L, 4, null));
                            LocalSettingsCommand.access$playEdit(LocalSettingsCommand.INSTANCE);
                        }
                        catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object saveSettings(String[] args2, Continuation<? super Unit> $completion) {
        Object object = BuildersKt.withContext(Dispatchers.getIO(), (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(args2, null){
            int label;
            final /* synthetic */ String[] $args;
            {
                this.$args = $args;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        if (this.$args.length <= 2) {
                            String string = this.$args[0].toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                            LocalSettingsCommand.access$chatSyntax(LocalSettingsCommand.INSTANCE, string + " save <name> [all/values/binds/states]...");
                            return Unit.INSTANCE;
                        }
                        File settingsFile = new File(FileManager.INSTANCE.getSettingsDir(), this.$args[2] + ".txt");
                        try {
                            boolean states;
                            String string;
                            if (settingsFile.exists()) {
                                settingsFile.delete();
                            }
                            settingsFile.createNewFile();
                            if (this.$args.length > 3) {
                                String string2 = StringUtils.INSTANCE.toCompleteString(this.$args, 3).toLowerCase(Locale.ROOT);
                                string = string2;
                                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                            } else {
                                string = "default";
                            }
                            String option = string;
                            boolean all = StringsKt.contains$default((CharSequence)option, "all", false, 2, null);
                            boolean bl = StringsKt.contains$default((CharSequence)option, "default", false, 2, null);
                            boolean values2 = all || bl || StringsKt.contains$default((CharSequence)option, "values", false, 2, null);
                            boolean binds = all || StringsKt.contains$default((CharSequence)option, "binds", false, 2, null);
                            boolean bl2 = states = all || bl || StringsKt.contains$default((CharSequence)option, "states", false, 2, null);
                            if (!(values2 || binds || states)) {
                                LocalSettingsCommand.access$chatSyntaxError(LocalSettingsCommand.INSTANCE);
                                return Unit.INSTANCE;
                            }
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a79Creating settings...");
                            String settingsScript = SettingsUtils.INSTANCE.generateScript(values2, binds, states);
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a79Saving settings...");
                            FilesKt.writeText$default(settingsFile, settingsScript, null, 2, null);
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a76Settings saved successfully.");
                        }
                        catch (Throwable throwable) {
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a7cFailed to create local config: \u00a73" + throwable.getMessage());
                            ClientUtils.INSTANCE.getLOGGER().error("Failed to create local config.", throwable);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object deleteSettings(String[] args2, Continuation<? super Unit> $completion) {
        Object object = BuildersKt.withContext(Dispatchers.getIO(), (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(args2, null){
            int label;
            final /* synthetic */ String[] $args;
            {
                this.$args = $args;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        if (this.$args.length <= 2) {
                            String string = this.$args[0].toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                            LocalSettingsCommand.access$chatSyntax(LocalSettingsCommand.INSTANCE, string + " delete <name>");
                            return Unit.INSTANCE;
                        }
                        File settingsFile = new File(FileManager.INSTANCE.getSettingsDir(), this.$args[2] + ".txt");
                        if (!settingsFile.exists()) {
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a7cSettings file does not exist!");
                            return Unit.INSTANCE;
                        }
                        settingsFile.delete();
                        LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a76Settings file deleted successfully.");
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object listSettings(Continuation<? super Unit> $completion) {
        Object object = BuildersKt.withContext(Dispatchers.getIO(), (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a7cSettings:");
                        File[] fileArray = FileManager.INSTANCE.getSettingsDir().listFiles();
                        if (fileArray == null) {
                            return Unit.INSTANCE;
                        }
                        for (File file : fileArray) {
                            String string = file.getName();
                            Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "> " + StringsKt.removeSuffix(string, (CharSequence)".txt"));
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object openSettingsFolder(Continuation<? super Unit> $completion) {
        Object object = BuildersKt.withContext(Dispatchers.getIO(), (Function2)new Function2<CoroutineScope, Continuation<? super Object>, Object>(null){
            int label;

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        Object object2;
                        ResultKt.throwOnFailure(object);
                        try {
                            object2 = Boxing.boxBoolean(Sys.openURL(FileManager.INSTANCE.getSettingsDir().getAbsolutePath()));
                        }
                        catch (Exception e2) {
                            ClientUtils.INSTANCE.getLOGGER().error("Failed to open settings folder.", (Throwable)e2);
                            LocalSettingsCommand.access$chat(LocalSettingsCommand.INSTANCE, "\u00a7cFailed to open settings folder.");
                            object2 = Unit.INSTANCE;
                        }
                        return object2;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<Object> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.length == 0) {
            return CollectionsKt.emptyList();
        }
        block0 : switch (args.length) {
            case 1: {
                var2_2 = new String[]{"delete", "list", "load", "save", "folder"};
                $this$filter$iv = CollectionsKt.listOf(var2_2);
                $i$f$filter = false;
                var4_7 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-filter-LocalSettingsCommand$tabComplete$1 = false;
                    if (!StringsKt.startsWith(it, args[0], true)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                v0 /* !! */  = (List)destination$iv$iv;
                break;
            }
            case 2: {
                v1 = args[0].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(v1, "toLowerCase(...)");
                var2_3 = v1;
                switch (var2_3.hashCode()) {
                    case 3327206: {
                        if (!var2_3.equals("load")) {
                            break;
                        }
                        ** GOTO lbl37
                    }
                    case 3522941: {
                        if (!var2_3.equals("save")) {
                            break;
                        }
                        ** GOTO lbl37
                    }
                    case -1335458389: {
                        if (!var2_3.equals("delete")) break;
lbl37:
                        // 3 sources

                        v2 = FileManager.INSTANCE.getSettingsDir().listFiles();
                        if (v2 == null) {
                            return CollectionsKt.emptyList();
                        }
                        $this$map$iv /* !! */  = settings = v2;
                        $i$f$map = false;
                        $i$f$filterTo = $this$map$iv /* !! */ ;
                        destination$iv$iv = new ArrayList<E>($this$map$iv /* !! */ .length);
                        $i$f$mapTo = false;
                        $i$a$-filter-LocalSettingsCommand$tabComplete$1 = ((void)$this$mapTo$iv$iv).length;
                        for (it = 0; it < $i$a$-filter-LocalSettingsCommand$tabComplete$1; ++it) {
                            var12_32 = item$iv$iv = $this$mapTo$iv$iv[it];
                            var14_35 = destination$iv$iv;
                            $i$a$-map-LocalSettingsCommand$tabComplete$2 = false;
                            v3 = it.getName();
                            Intrinsics.checkNotNullExpressionValue(v3, "getName(...)");
                            var14_35.add(StringsKt.removeSuffix(v3, (CharSequence)".txt"));
                        }
                        $this$map$iv /* !! */  = (List)destination$iv$iv;
                        $i$f$filter = false;
                        $this$mapTo$iv$iv = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            it = (String)element$iv$iv;
                            $i$a$-filter-LocalSettingsCommand$tabComplete$3 = false;
                            if (!StringsKt.startsWith(it, args[1], true)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        v0 /* !! */  = (List)destination$iv$iv;
                        break block0;
                    }
                }
                v0 /* !! */  = CollectionsKt.emptyList();
                break;
            }
            case 3: {
                v4 = args[0].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(v4, "toLowerCase(...)");
                if (Intrinsics.areEqual(v4, "save")) {
                    settings = new String[]{"all", "default", "values", "binds", "states"};
                    $this$filter$iv = CollectionsKt.listOf(settings);
                    $i$f$filter = false;
                    $i$f$filter = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (String)element$iv$iv;
                        $i$a$-filter-LocalSettingsCommand$tabComplete$4 = false;
                        if (!StringsKt.startsWith(it, args[2], true)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    v0 /* !! */  = (List)destination$iv$iv;
                    break;
                }
                v0 /* !! */  = CollectionsKt.emptyList();
                break;
            }
            default: {
                v0 /* !! */  = CollectionsKt.emptyList();
            }
        }
        return v0 /* !! */ ;
    }

    public static final /* synthetic */ Object access$loadSettings(LocalSettingsCommand $this, String[] args2, Continuation $completion) {
        return $this.loadSettings(args2, $completion);
    }

    public static final /* synthetic */ Object access$saveSettings(LocalSettingsCommand $this, String[] args2, Continuation $completion) {
        return $this.saveSettings(args2, $completion);
    }

    public static final /* synthetic */ Object access$deleteSettings(LocalSettingsCommand $this, String[] args2, Continuation $completion) {
        return $this.deleteSettings(args2, $completion);
    }

    public static final /* synthetic */ Object access$listSettings(LocalSettingsCommand $this, Continuation $completion) {
        return $this.listSettings($completion);
    }

    public static final /* synthetic */ Object access$openSettingsFolder(LocalSettingsCommand $this, Continuation $completion) {
        return $this.openSettingsFolder($completion);
    }

    public static final /* synthetic */ void access$chatSyntax(LocalSettingsCommand $this, String syntax) {
        $this.chatSyntax(syntax);
    }

    public static final /* synthetic */ void access$chat(LocalSettingsCommand $this, String msg) {
        $this.chat(msg);
    }

    public static final /* synthetic */ void access$playEdit(LocalSettingsCommand $this) {
        $this.playEdit();
    }

    public static final /* synthetic */ void access$chatSyntaxError(LocalSettingsCommand $this) {
        $this.chatSyntaxError();
    }
}

