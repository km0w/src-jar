/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.net.URI;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apiguardian.api.API;
import org.junit.jupiter.api.DynamicNode;
import org.junit.platform.commons.util.Preconditions;

@API(status=API.Status.MAINTAINED, since="5.3")
public class DynamicContainer
extends DynamicNode {
    private final Stream<? extends DynamicNode> children;

    public static DynamicContainer dynamicContainer(String displayName, Iterable<? extends DynamicNode> dynamicNodes) {
        return DynamicContainer.dynamicContainer(displayName, null, StreamSupport.stream(dynamicNodes.spliterator(), false));
    }

    public static DynamicContainer dynamicContainer(String displayName, Stream<? extends DynamicNode> dynamicNodes) {
        return DynamicContainer.dynamicContainer(displayName, null, dynamicNodes);
    }

    public static DynamicContainer dynamicContainer(String displayName, URI testSourceUri, Stream<? extends DynamicNode> dynamicNodes) {
        return new DynamicContainer(displayName, testSourceUri, dynamicNodes);
    }

    private DynamicContainer(String displayName, URI testSourceUri, Stream<? extends DynamicNode> children2) {
        super(displayName, testSourceUri);
        Preconditions.notNull(children2, "children must not be null");
        this.children = children2;
    }

    public Stream<? extends DynamicNode> getChildren() {
        return this.children;
    }
}

