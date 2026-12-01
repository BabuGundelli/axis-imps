package olivecrypto.imps.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PropertyConfigurationDto {
    private Long id;
    private String source;
    private String propertyName;
    private String propertyValue;
}
