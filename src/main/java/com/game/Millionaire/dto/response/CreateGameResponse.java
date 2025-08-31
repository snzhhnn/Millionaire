package com.game.Millionaire.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class CreateGameResponse {
    private UUID id;
    private LocalDate startDate;
    private Integer winningAmount;
}
