package com.app.quantitymeasurement.entity;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

// uc17: validated request payload for a quantity operation
/** Defines the QuantityInputDTO quantity measurement component.
 * Provides the implementation and public behavior for this source file.
 */
public class QuantityInputDTO {

    @NotNull(message = "thisQuantityDTO is required")
    @Valid
    private QuantityDTO thisQuantityDTO;

    @NotNull(message = "thatQuantityDTO is required")
    @Valid
    private QuantityDTO thatQuantityDTO;

    @Valid
    private QuantityDTO targetUnitDTO;

    public QuantityInputDTO() {
    }

    public QuantityDTO getThisQuantityDTO() { return thisQuantityDTO; }
    public void setThisQuantityDTO(QuantityDTO thisQuantityDTO) {
        this.thisQuantityDTO = thisQuantityDTO;
    }
    public QuantityDTO getThatQuantityDTO() { return thatQuantityDTO; }
    public void setThatQuantityDTO(QuantityDTO thatQuantityDTO) {
        this.thatQuantityDTO = thatQuantityDTO;
    }
    public QuantityDTO getTargetUnitDTO() { return targetUnitDTO; }
    public void setTargetUnitDTO(QuantityDTO targetUnitDTO) {
        this.targetUnitDTO = targetUnitDTO;
    }
}
