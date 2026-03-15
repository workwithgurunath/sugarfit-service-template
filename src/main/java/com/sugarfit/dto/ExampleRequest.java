
package com.sugarfit.dto;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
 
@Data
public class ExampleRequest {
    @NotNull(message = "userId is required")
    private String userId;
    
    @NotNull(message = "value is required")
    private Integer value;
}