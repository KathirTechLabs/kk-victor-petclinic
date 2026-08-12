package victor.training.petclinic.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class OwnerPageDto {

    @Schema(description = "The owners on the current page.")
    private List<OwnerDto> content;

    @Schema(example = "42", description = "Total number of owners across all pages.")
    private long totalElements;

    @Schema(example = "9", description = "Total number of pages.")
    private int totalPages;

    @Schema(example = "0", description = "The current (zero-based) page number.")
    private int number;

    @Schema(example = "5", description = "The page size (rows per page).")
    private int size;
}
