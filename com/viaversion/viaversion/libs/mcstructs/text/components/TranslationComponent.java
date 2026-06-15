/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.viaversion.viaversion.libs.mcstructs.text.components;

import com.viaversion.viaversion.libs.mcstructs.converter.ConsumerTracking;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import com.viaversion.viaversion.libs.mcstructs.text.TextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.viaversion.libs.mcstructs.text.translation.Translator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import lombok.Generated;

public class TranslationComponent
extends TextComponent {
    private static final Pattern ARG_PATTERN = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");
    private String key;
    private Object[] args;
    @Nullable
    private String fallback;
    private Translator translator = Translator.GLOBAL;

    public TranslationComponent(String key, List<?> args2) {
        this.key = key;
        this.args = args2.toArray();
    }

    public TranslationComponent(String key, Object ... args2) {
        this.key = key;
        this.args = args2;
    }

    public String getKey() {
        return this.key;
    }

    public TranslationComponent setKey(String key) {
        this.key = key;
        return this;
    }

    public Object[] getArgs() {
        return this.args;
    }

    public TranslationComponent setArgs(Object[] args2) {
        this.args = args2;
        return this;
    }

    @Nullable
    public String getFallback() {
        return this.fallback;
    }

    public TranslationComponent setFallback(@Nullable String fallback) {
        this.fallback = fallback;
        return this;
    }

    public TranslationComponent setTranslator(@Nullable Translator translator) {
        this.translator = translator == null ? Translator.GLOBAL : translator;
        return this;
    }

    public TextComponent resolveIntoComponents() {
        ArrayList<TextComponent> components = new ArrayList<TextComponent>();
        String translated = this.translator.translate(this.key);
        if (translated == null) {
            translated = this.fallback;
        }
        if (translated == null) {
            translated = this.key;
        }
        Matcher matcher = ARG_PATTERN.matcher(translated);
        int argIndex = 0;
        int start = 0;
        while (matcher.find(start)) {
            int matchStart = matcher.start();
            int matchEnd = matcher.end();
            if (matchStart > start) {
                components.add(new StringComponent(String.format(translated.substring(start, matchStart), new Object[0])));
            }
            start = matchEnd;
            String argType = matcher.group(2);
            String match = translated.substring(matchStart, matchEnd);
            if (argType.equals("%") && match.equals("%%")) {
                components.add(new StringComponent("%"));
                continue;
            }
            if (!argType.equals("s")) {
                throw new IllegalStateException("Unsupported format: '" + match + "'");
            }
            String rawIndex = matcher.group(1);
            int index = rawIndex == null ? argIndex++ : Integer.parseInt(rawIndex) - 1;
            if (index >= this.args.length) continue;
            Object arg = this.args[index];
            if (arg instanceof TextComponent) {
                components.add((TextComponent)arg);
                continue;
            }
            if (arg == null) {
                components.add(new StringComponent("null"));
                continue;
            }
            components.add(new StringComponent(arg.toString()));
        }
        if (start < translated.length()) {
            components.add(new StringComponent(String.format(translated.substring(start), new Object[0])));
        }
        StringComponent out = new StringComponent();
        out.setStyle(this.getStyle());
        components.forEach(out::append);
        return out;
    }

    @Override
    public String asLegacyFormatString() {
        return this.resolveIntoComponents().asLegacyFormatString();
    }

    @Override
    public String asSingleString() {
        return this.resolveIntoComponents().asUnformattedString();
    }

    @Override
    public void asSingleString(ConsumerTracking converter, TextComponent.ComponentConsumer consumer) {
        if (consumer instanceof TranslatableContentConsumer) {
            if (converter != null) {
                converter.setCurrentConsumer(consumer);
            }
            this.resolveIntoComponents().visit(converter, consumer);
        } else {
            TranslatableContentConsumer translatableConsumer = new TranslatableContentConsumer(consumer);
            if (converter != null) {
                converter.setCurrentConsumer(translatableConsumer);
            }
            this.resolveIntoComponents().visit(converter, translatableConsumer);
        }
    }

    @Override
    public TextComponent copy() {
        return this.copyMetaTo(this.shallowCopy());
    }

    @Override
    public TextComponent shallowCopy() {
        Object[] copyArgs = new Object[this.args.length];
        for (int i2 = 0; i2 < this.args.length; ++i2) {
            Object arg = this.args[i2];
            copyArgs[i2] = arg instanceof TextComponent ? ((TextComponent)arg).copy() : arg;
        }
        TranslationComponent copy = new TranslationComponent(this.key, copyArgs);
        copy.translator = this.translator;
        return copy.setStyle(this.getStyle().copy());
    }

    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("key", this.key).add("args", this.args, args2 -> ((Object[])args2).length > 0, Arrays::toString).add("translator", this.translator, translator -> translator != Translator.GLOBAL).toString();
    }

    @Override
    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TranslationComponent)) {
            return false;
        }
        TranslationComponent other = (TranslationComponent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        String this$key = this.getKey();
        String other$key = other.getKey();
        if (this$key == null ? other$key != null : !this$key.equals(other$key)) {
            return false;
        }
        if (!Arrays.deepEquals(this.getArgs(), other.getArgs())) {
            return false;
        }
        String this$fallback = this.getFallback();
        String other$fallback = other.getFallback();
        if (this$fallback == null ? other$fallback != null : !this$fallback.equals(other$fallback)) {
            return false;
        }
        Translator this$translator = this.translator;
        Translator other$translator = other.translator;
        return !(this$translator == null ? other$translator != null : !this$translator.equals(other$translator));
    }

    @Override
    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof TranslationComponent;
    }

    @Override
    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result2 = super.hashCode();
        String $key = this.getKey();
        result2 = result2 * 59 + ($key == null ? 43 : $key.hashCode());
        result2 = result2 * 59 + Arrays.deepHashCode(this.getArgs());
        String $fallback = this.getFallback();
        result2 = result2 * 59 + ($fallback == null ? 43 : $fallback.hashCode());
        Translator $translator = this.translator;
        result2 = result2 * 59 + ($translator == null ? 43 : $translator.hashCode());
        return result2;
    }

    private static final class TranslatableContentConsumer
    implements TextComponent.ComponentConsumer {
        private static final IllegalArgumentException EX = new IllegalArgumentException("Too long");
        private final TextComponent.ComponentConsumer runnable;
        private int visited;

        private TranslatableContentConsumer(TextComponent.ComponentConsumer runnable2) {
            this.runnable = runnable2;
        }

        @Override
        public void accept(String s) {
            if (this.visited++ > 32) {
                throw EX;
            }
            this.runnable.accept(s);
        }

        @Override
        public TextComponent.ComponentConsumer withConsumer(TextComponent.ComponentConsumer consumer) {
            TranslatableContentConsumer newConsumer = new TranslatableContentConsumer(consumer);
            newConsumer.visited = this.visited;
            return newConsumer;
        }
    }
}

