package org.lucas.tabelafipe.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Vehicle(
        @JsonAlias("price") String price,
        @JsonAlias("model") String model,
        @JsonAlias("modelYear") Integer year,
        @JsonAlias("fuel") String fuel
) {
}
