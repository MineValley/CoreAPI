package eu.minevalley.core.api.virtual.modifier;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Contract;

import javax.annotation.Nonnull;

@SuppressWarnings("unused")
public interface BillboardModifier<T extends BillboardModifier<T>> {

    /**
     * Sets the billboard mode of the entity
     *
     * @param billboard billboard to set
     * @return this
     * @throws IllegalArgumentException if the billboard is null
     */
    @Nonnull
    @Contract("_ -> this")
    T setBillboard(@Nonnull Billboard billboard) throws IllegalArgumentException;

    /**
     * Update the billboard
     */
    void updateBillboard();

    @Getter
    @RequiredArgsConstructor(access = AccessLevel.PRIVATE)
    enum Billboard {

        FIXED(0),
        VERTICAL(1),
        HORIZONTAL(2),
        CENTER(3);

        private final int id;
    }
}