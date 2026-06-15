/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.data;

import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ChatNewlineRewriter {
    public static List<JsonObject> splitChatComponentByNewline(JsonElement element) {
        return ChatNewlineRewriter.splitChatComponentByNewline(element, new JsonObject());
    }

    private static List<JsonObject> splitChatComponentByNewline(JsonElement element, JsonObject inheritedStyle) {
        ArrayList<JsonObject> results = new ArrayList<JsonObject>();
        if (element == null || element.isJsonNull()) {
            return results;
        }
        if (element.isJsonPrimitive()) {
            String text = element.getAsString();
            for (String part : text.split("\n", -1)) {
                JsonObject obj = inheritedStyle.deepCopy();
                obj.addProperty("text", part);
                results.add(obj);
            }
            return results;
        }
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                results.addAll(ChatNewlineRewriter.splitChatComponentByNewline(child, inheritedStyle));
            }
            return results;
        }
        if (!element.isJsonObject()) {
            return results;
        }
        JsonObject obj = element.getAsJsonObject();
        JsonObject currentStyle = inheritedStyle.deepCopy();
        for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            String key = entry.getKey();
            if ("text".equals(key) || "extra".equals(key)) continue;
            currentStyle.add(key, entry.getValue());
        }
        ArrayList<JsonElement> ordered = new ArrayList<JsonElement>();
        if (obj.has("text")) {
            ordered.add(obj.get("text"));
        }
        if (obj.has("extra") && obj.get("extra").isJsonArray()) {
            for (JsonElement extra : obj.getAsJsonArray("extra")) {
                ordered.add(extra);
            }
        }
        if (ordered.isEmpty()) {
            results.add(currentStyle);
            return results;
        }
        ArrayList<JsonObject> currentLine = new ArrayList<JsonObject>();
        for (JsonElement part : ordered) {
            if (part == null || part.isJsonNull()) continue;
            if (part.isJsonPrimitive()) {
                String text = part.getAsString();
                String[] split = text.split("\n", -1);
                for (int i2 = 0; i2 < split.length; ++i2) {
                    JsonObject piece = currentStyle.deepCopy();
                    piece.addProperty("text", split[i2]);
                    currentLine.add(piece);
                    if (i2 >= split.length - 1) continue;
                    results.add(ChatNewlineRewriter.mergeLine(currentLine));
                    currentLine.clear();
                }
                continue;
            }
            if (!part.isJsonObject() && !part.isJsonArray()) continue;
            List<JsonObject> splitParts = ChatNewlineRewriter.splitChatComponentByNewline(part, currentStyle);
            for (int i3 = 0; i3 < splitParts.size(); ++i3) {
                currentLine.add(splitParts.get(i3));
                if (i3 >= splitParts.size() - 1) continue;
                results.add(ChatNewlineRewriter.mergeLine(currentLine));
                currentLine.clear();
            }
        }
        if (!currentLine.isEmpty()) {
            results.add(ChatNewlineRewriter.mergeLine(currentLine));
        }
        return results;
    }

    private static JsonObject mergeLine(List<JsonObject> lineParts) {
        if (lineParts.isEmpty()) {
            JsonObject empty = new JsonObject();
            empty.addProperty("text", "");
            return empty;
        }
        JsonObject first2 = lineParts.get(0);
        if (lineParts.size() == 1) {
            return first2;
        }
        JsonArray extra = new JsonArray();
        for (int i2 = 1; i2 < lineParts.size(); ++i2) {
            extra.add(lineParts.get(i2));
        }
        first2.add("extra", extra);
        return first2;
    }
}

