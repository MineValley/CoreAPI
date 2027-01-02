package eu.minevalley.core.api.virtual.display;

import eu.minevalley.core.api.virtual.modifier.*;
import eu.minevalley.core.api.virtual.riding.Passenger;
import eu.minevalley.core.api.virtual.riding.Vehicle;
import org.bukkit.Location;
import org.jetbrains.annotations.Contract;

import javax.annotation.Nonnull;

public interface Display<T extends Display<T>> extends
        Passenger, Vehicle, BillboardModifier<T>, BrightnessModifier<T>, InteractionModifier<T>,
        InterpolationModifier<T>, LocationModifier<T>, MetadataModifier<T>, PassengerModifier<T>,
        RotationModifier<T>, ScaleModifier<T>, TranslationModifier<T>, VehicleModifier<T>,
        VisibilityModifier<T> {

    /**
     * Set the location of the display
     *
     * <br>
     * <b>Note:</b> This does not ignore the yaw and pitch values.
     *
     * @param location the location
     * @return the current instance
     */
    @Override
    @Nonnull
    @Contract("_ -> this")
    T setLocation(@Nonnull Location location);
}
