package eu.minevalley.core.api.virtual.modifier;

import org.jetbrains.annotations.Contract;

import javax.annotation.Nonnegative;
import javax.annotation.Nonnull;

@SuppressWarnings("unused")
public interface BrightnessModifier<T extends BrightnessModifier<T>> {

    /**
     * Set the brightness
     *
     * @param blockLight blockLight, must be between 0-15
     * @param skyLight   skyLight, must be between 0-15
     * @return this
     * @throws IllegalArgumentException if blockLight or skyLight is not between 0-15
     */
    @Nonnull
    @Contract("_, _ -> this")
    T setBrightness(@Nonnegative int blockLight, @Nonnegative int skyLight) throws IllegalArgumentException;

    /**
     * Update the brightness
     */
    void updateBrightness();
}