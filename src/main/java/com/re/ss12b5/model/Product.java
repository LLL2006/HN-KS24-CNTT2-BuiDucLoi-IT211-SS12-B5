package com.re.ss12b5.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JacksonXmlRootElement(localName = "product")
public class Product {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
}
