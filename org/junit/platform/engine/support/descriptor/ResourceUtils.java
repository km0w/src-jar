/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.support.descriptor;

import java.net.URI;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.StringUtils;

final class ResourceUtils {
    private ResourceUtils() {
    }

    static URI stripQueryComponent(URI uri) {
        Preconditions.notNull(uri, "URI must not be null");
        if (StringUtils.isBlank(uri.getQuery())) {
            return uri;
        }
        String uriAsString = uri.toString();
        return URI.create(uriAsString.substring(0, uriAsString.indexOf(63)));
    }
}

