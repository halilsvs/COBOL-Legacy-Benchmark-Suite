package com.investment.portfolio.batch;

import com.investment.portfolio.dto.TransactionDto;
import com.investment.portfolio.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Batch Configuration - implements batch processing jobs
 * Matches COBOL batch programs: RCVPRC00, PORTTRAN, POSUPDT, HISTLD00
 */
@Configuration
@RequiredArgsConstructor
public class BatchConfiguration {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final TransactionService transactionService;

    /**
     * Transaction Processing Job (matches PORTTRAN COBOL program)
     */
    @Bean
    public Job transactionProcessingJob(Step transactionProcessingStep) {
        return new JobBuilder("transactionProcessingJob", jobRepository)
            .start(transactionProcessingStep)
            .build();
    }

    @Bean
    public Step transactionProcessingStep(
            ItemReader<TransactionDto> transactionReader,
            ItemProcessor<TransactionDto, TransactionDto> transactionProcessor,
            ItemWriter<TransactionDto> transactionWriter) {
        return new StepBuilder("transactionProcessingStep", jobRepository)
            .<TransactionDto, TransactionDto>chunk(100, transactionManager)
            .reader(transactionReader)
            .processor(transactionProcessor)
            .writer(transactionWriter)
            .build();
    }

    /**
     * Position Update Job (matches POSUPDT COBOL program)
     */
    @Bean
    public Job positionUpdateJob(Step positionUpdateStep) {
        return new JobBuilder("positionUpdateJob", jobRepository)
            .start(positionUpdateStep)
            .build();
    }

    @Bean
    public Step positionUpdateStep() {
        return new StepBuilder("positionUpdateStep", jobRepository)
            .tasklet((contribution, chunkContext) -> {
                // Position update logic
                return org.springframework.batch.repeat.RepeatStatus.FINISHED;
            }, transactionManager)
            .build();
    }

    /**
     * History Loader Job (matches HISTLD00 COBOL program)
     */
    @Bean
    public Job historyLoaderJob(Step historyLoaderStep) {
        return new JobBuilder("historyLoaderJob", jobRepository)
            .start(historyLoaderStep)
            .build();
    }

    @Bean
    public Step historyLoaderStep() {
        return new StepBuilder("historyLoaderStep", jobRepository)
            .tasklet((contribution, chunkContext) -> {
                // History loading logic
                return org.springframework.batch.repeat.RepeatStatus.FINISHED;
            }, transactionManager)
            .build();
    }
}
