package com.codetiger.pipeline;

import com.codetiger.pipeline.model.Pipeline;
import com.codetiger.pipeline.model.Stage;
import com.codetiger.pipeline.model.StageType;
import com.codetiger.pipeline.repository.PipelineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final PipelineRepository pipelineRepository;

    @Override
    public void run(String... args) {
        if (pipelineRepository.count() == 0) {
            Pipeline prodPipeline = Pipeline.builder()
                    .name("CodeTiger-Prod-Deploy")
                    .description("AutoRABIT style metadata deployment to production")
                    .build();

            prodPipeline.addStage(Stage.builder().name("Validate").type(StageType.TEST).stageOrder(1).build());
            prodPipeline.addStage(Stage.builder().name("Build Artifact").type(StageType.BUILD).stageOrder(2).build());
            prodPipeline.addStage(Stage.builder().name("Deploy").type(StageType.DEPLOY).stageOrder(3).build());

            pipelineRepository.save(prodPipeline);

            Pipeline stagingPipeline = Pipeline.builder()
                    .name("Staging-Sync")
                    .description("Syncs latest features to Staging Sandbox")
                    .build();

            stagingPipeline.addStage(Stage.builder().name("Pull Metadata").type(StageType.CUSTOM).stageOrder(1).build());
            stagingPipeline.addStage(Stage.builder().name("Run Apex Tests").type(StageType.TEST).stageOrder(2).build());
            stagingPipeline.addStage(Stage.builder().name("Deploy").type(StageType.DEPLOY).stageOrder(3).build());
            
            // Adding a failing stage simulation
            stagingPipeline.addStage(Stage.builder().name("FailMe").type(StageType.CUSTOM).stageOrder(4).build());

            pipelineRepository.save(stagingPipeline);
        }
    }
}
