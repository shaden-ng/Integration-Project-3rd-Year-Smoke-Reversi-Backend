package be.kdg.reversibackend.infrastructure.converters;

//import be.kdg.reversibackend.domain.Cell;
import be.kdg.reversibackend.domain.Disc;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import tools.jackson.databind.ObjectMapper;

@Converter
public class CellArrayConverter implements AttributeConverter<Disc[][], String> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(Disc[][] attribute) {
        try {
            return objectMapper.writeValueAsString(attribute);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert Cell[][] to JSON", e);
        }
    }

    @Override
    public Disc[][] convertToEntityAttribute(String dbData) {
        try {
            return objectMapper.readValue(dbData, Disc[][].class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON to Cell[][]", e);
        }
    }
}