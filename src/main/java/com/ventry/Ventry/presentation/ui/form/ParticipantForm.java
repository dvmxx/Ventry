package com.ventry.Ventry.presentation.ui.form;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ParticipantForm {
    private String firstName;
    private String lastName;
    private List<Long> selectedPackages;
}
