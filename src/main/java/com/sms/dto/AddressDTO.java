package com.sms.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {

    private Long id;

    private String type;

    private String city;

    private String state;

    private String pincode;
}