package com.ahorra.feature.user.model;

import com.ahorra.feature.user.enums.UserStatus;
import com.ahorra.feature.user.enums.ThemeMode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/** A registered Ahorra user, linked to their internal-auth-server identity. */
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "internal_auth_id")
    private String internalAuthId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "username")
    private String username;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "age")
    private int age;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status = UserStatus.ACTIVE;

    @Column(name = "reminder_enabled", nullable = false)
    private boolean reminderEnabled;

    @Enumerated(EnumType.STRING)
    @Column(name = "theme", length = 10)
    private ThemeMode theme;

    @Column(name = "date_of_birth")
    private String dateOfBirth;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}