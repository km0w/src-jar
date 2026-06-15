/*
 * Decompiled with CFR 0.152.
 */
package net.vitox;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.vitox.Particle;
import net.vitox.particle.util.RenderUtils;

public class ParticleGenerator {
    private final List<Particle> particles = new ArrayList<Particle>();
    private final int amount;
    private int prevWidth;
    private int prevHeight;

    public ParticleGenerator(int amount) {
        this.amount = amount;
    }

    public void draw(int mouseX, int mouseY) {
        if (this.particles.isEmpty() || this.prevWidth != MinecraftInstance.mc.displayWidth || this.prevHeight != MinecraftInstance.mc.displayHeight) {
            this.particles.clear();
            this.create();
        }
        this.prevWidth = MinecraftInstance.mc.displayWidth;
        this.prevHeight = MinecraftInstance.mc.displayHeight;
        for (Particle particle : this.particles) {
            boolean mouseOver;
            particle.fall();
            particle.interpolation();
            int range = 50;
            boolean bl = mouseOver = (float)mouseX >= particle.x - (float)range && (float)mouseY >= particle.y - (float)range && (float)mouseX <= particle.x + (float)range && (float)mouseY <= particle.y + (float)range;
            if (mouseOver) {
                this.particles.stream().filter(part -> part.getX() > particle.getX() && part.getX() - particle.getX() < (float)range && particle.getX() - part.getX() < (float)range && (part.getY() > particle.getY() && part.getY() - particle.getY() < (float)range || particle.getY() > part.getY() && particle.getY() - part.getY() < (float)range)).forEach(connectable -> particle.connect(connectable.getX(), connectable.getY()));
            }
            RenderUtils.drawCircle(particle.getX(), particle.getY(), particle.size, -1);
        }
    }

    private void create() {
        Random random = new Random();
        for (int i2 = 0; i2 < this.amount; ++i2) {
            this.particles.add(new Particle(random.nextInt(MinecraftInstance.mc.displayWidth), random.nextInt(MinecraftInstance.mc.displayHeight)));
        }
    }
}

