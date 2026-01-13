package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "participant")
@Entity
public class ParticipantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDateTime checkedInAt;
    private LocalDateTime checkedOutAt;

    @ElementCollection
    @CollectionTable(name = "participant_booked_package", joinColumns = @JoinColumn(name = "participant_id"))
    private List<BookedPackageEntity> bookedPackages = new ArrayList<>();

    public ParticipantEntity(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }
}
