package com.mnfranca.algatransito.api.model.input;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProprietarioSimplesInput {

    @NotNull
    private Long id;

}
