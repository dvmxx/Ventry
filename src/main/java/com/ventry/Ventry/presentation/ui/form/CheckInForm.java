package com.ventry.Ventry.presentation.ui.form;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class CheckInForm {
    List<CheckInParticipantForm> participants;
}
