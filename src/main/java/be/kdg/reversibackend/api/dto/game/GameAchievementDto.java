package be.kdg.reversibackend.api.dto.game;

public record GameAchievementDto(
        String name,
        String description,
        String iconUrl,
        int pointsReward,
        String criteriaType,
        String criteriaConfig,
        boolean requiresProgress
) {
}