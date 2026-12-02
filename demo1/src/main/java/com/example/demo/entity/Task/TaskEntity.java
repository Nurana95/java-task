package com.example.demo.entity.Task;

import com.example.demo.entity.User.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDateTime;



@Entity
@Table(name = "tasks")
@AllArgsConstructor
// so vsemi polyami constructora
@NoArgsConstructor
// so svoimi i ti sam piwew constructor,  HIBERNATE NE MOJET SAM SOZDAT CONSTRUCTOR I NUJEN PUSTOY CONSTRUCTOR
// I PRI POMOWI ALLARGS ZAPOLNYAET IX
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
//SRAVNENIE OBJECTI S ODINAKOVIMI ID  MEJDU SOBOY S ODINAKOQOMI  ID
@ToString(exclude = {"createdBy", "assignee"})
// CTOB UVIDET V LOG I CONSOLE TEKST PROBLEMI KODA KTO SOZDAL I UKAZIVAET NA ISPOLNITELYA
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    Integer id;
    @Column(name = "title", nullable = false, unique = true, length = 40)
    String title;
    @Column(name = "description", columnDefinition = "TEXT", length = 2000)
    String description;
    @Column(name = "task_status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    TaskStatus taskStatus;
    @Column(name = "task_priority", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    TaskPriority taskPriority;
    @Column(name = "task_weight")
    Short taskWeight;
    @Column(name = "status", nullable = false)
    Boolean status;
    @Column(name = "created_at", nullable = false, updatable = false)
    LocalDateTime createdAt;
    @Column(name = "update_at")
    LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    //MNOQO ZADAC 1 AVTOR ILI ISPOLNITEL. STRATEGIYA ZAQRUSKI LAZY - JDET OBROWENIE K DANNIMI NE BERET VSE
    //EAGER- BERET VSE DANNIE DOLQOE ZAQRUZKA I PAMYAT ZAPOLNYAETSYA
    @JoinColumn(name = "created_by")
    //XRANIT FOREIGN Key
    // FOREIGN KEY (created_by) REFERENCES users(id),
    UserEntity createdBy;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignee_id", nullable = true)
    //   FOREIGN KEY (assignee_id) REFERENCES users(id)
    UserEntity assignee;

    @PrePersist
    // eto insert v sql  lifecycle call backs pered 1 soxranenim novoy zapisi DATABASE
    public void onCreate() {
        if(taskStatus == null) {
            taskStatus = TaskStatus.TODO;
        }

        if(status == null) {
            status = true;
        }

        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    //
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}