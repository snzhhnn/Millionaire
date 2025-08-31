package com.game.Millionaire.dto.request;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class CreateGameRequest {
    private UUID id;
    private LocalDate startDate;
    private Integer winningAmount;
}
