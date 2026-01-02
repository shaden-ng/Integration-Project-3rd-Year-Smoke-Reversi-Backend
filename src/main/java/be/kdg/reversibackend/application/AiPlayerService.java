package be.kdg.reversibackend.application;

import be.kdg.reversibackend.api.dto.ai.AiPlayerRequest;
import be.kdg.reversibackend.api.dto.ai.AiPlayerResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
@Transactional
public class AiPlayerService {

    private final RestTemplate restTemplate;
    private final String aiServiceUrl;
    private final String apiKey;

    public AiPlayerService(RestTemplate restTemplate, @Value("${ai.service.url}") String aiServiceUrl, @Value("${ai.service.api-key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.aiServiceUrl = aiServiceUrl;
        this.apiKey = apiKey;
    }

    public AiPlayerResponse getAiMove(AiPlayerRequest request) {
        String url = aiServiceUrl + "/ai-player/move";

//        logger.info("Requesting AI move from: {}", url);
//        logger.debug("Request body: {}", request);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-API-Key", apiKey);

        HttpEntity<AiPlayerRequest> entity = new HttpEntity<>(request, headers);

        try {
            AiPlayerResponse response = restTemplate.postForObject(
                    url,
                    entity,
                    AiPlayerResponse.class
            );

            return response;
        } catch (Exception e) {
//            logger.error("Error calling AI service: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to get AI move: " + e.getMessage(), e);
        }
    }
}
