package com.example.it211_ss2_bai3.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JacksonXmlRootElement(localName = "Item")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Item {
    private Long id;
    private String name;
    private int quantity;
}
