package br.com.globalsolution.globalsolutionjava.modules.checkin.entities;

import br.com.globalsolution.globalsolutionjava.modules.auth.entities.User;
import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.MoodLevel;
import br.com.globalsolution.globalsolutionjava.modules.checkin.enums.StressLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "gs_employee_checkins")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCheckin {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MoodLevel mood;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StressLevel stress;

    @Column(nullable = true)
    private String symptoms;
}