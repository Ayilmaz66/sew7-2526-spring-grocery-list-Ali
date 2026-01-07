package at.ac.tgm.dto;

import jakarta.validation.constraints.NotBlank;import jakarta.validation.constraints.NotEmpty;import jakarta.validation.constraints.NotNull;import jakarta.validation.constraints.Size;import lombok.AllArgsConstructor;import lombok.Getter;import lombok.NoArgsConstructor;import lombok.Setter;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class GroceryItemDto {

    private Long id;
    @NotNull @NotBlank @Size(max=255)
    private String name;
    private Integer amount;
    private Boolean collected;

    public void correctErrors(){
        this.name = this.name.trim();
        if(this.amount == null || this.amount == 0)
            this.amount = 1;
        if(this.amount < 0)
            this.amount *= -1;
        if(this.collected == null)
            this.collected = false;
    }

}
