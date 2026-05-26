package com.codetiger.pipeline.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pipelines")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pipeline {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String description;

    @OneToMany(mappedBy = "pipeline", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("stageOrder ASC")
    @Builder.Default
    private List<Stage> stages = new ArrayList<>();

    public void addStage(Stage stage) {
        stages.add(stage);
        stage.setPipeline(this);
    }

    public void removeStage(Stage stage) {
        stages.remove(stage);
        stage.setPipeline(null);
    }
}
