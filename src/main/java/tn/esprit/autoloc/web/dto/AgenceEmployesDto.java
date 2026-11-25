package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AgenceEmployesDto extends AgenceDto {

    @Valid
    private List<EmployeDto> employes = new ArrayList<>();
}