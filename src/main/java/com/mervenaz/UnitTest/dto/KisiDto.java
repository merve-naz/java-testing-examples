package com.mervenaz.UnitTest.dto;


import lombok.*;
import java.util.List;
import jakarta.validation.constraints.NotNull;




@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = {"id"})
@ToString

public class KisiDto {
    private Long id;
    @NotNull
    private String adi;

    private String soyadi;

    private List<String> adresler;
}