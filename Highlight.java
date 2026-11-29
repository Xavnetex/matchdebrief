package com.haktanyurur.matchdebrief.entity;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Maçtaki öne çıkan bir an. Maç kaydına bağlı ayrı tabloda tutulur. */
@Embeddable
public record Highlight(
        @Min(0) @Max(130) int minuteNo,
        @NotBlank @Size(max = 200) String description) {
}