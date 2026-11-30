package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
@FieldDefaults(level=AccessLevel.PRIVATE)

public class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include @ToString.Include
    Integer id;
    @Column(name = "title", nullable = false, unique = true, length = 40)
    String title;
    @Column(name = "description", columnDefinition = "TEXT", length = 2000)
    String description;
    @Column(name = "task_status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    TaskStatus taskStatus=TaskStatus.TODO;
    @Column(name = "task_priority", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    TaskPriority taskPriority;
    @Column(name = "task_weight")
    Short taskWeight;
    @Column(name = "status",nullable = false)
    Boolean status;
    @Column(name = "created_at", nullable = false, updatable = false)
    LocalDateTime createdAt;
    @Column(name = "update_at")
    LocalDateTime updateAt;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "created_by")
UserEntity createdBy;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned")
    UserEntity assignId;

    @PrePersist
    public  void onCreate(){
        if (taskStatus==null){
            taskStatus=TaskStatus.TODO;
        }
        if (status==null){
            status=true;
        }

        createdAt=LocalDateTime.now();
    }

}