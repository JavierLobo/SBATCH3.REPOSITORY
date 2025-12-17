// CustomChunkListener.java
package com.javierlobo.sb3.auditoria.listeners;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.ChunkListener;
import org.springframework.batch.core.scope.context.ChunkContext;

public class CustomChunkListener implements ChunkListener {
    
    private static final Logger log = Logger.getLogger(CustomChunkListener.class.getName());

    @Override
    public void afterChunk(ChunkContext context) {
        // long read = context.getStepContext().getStepExecution().getReadCount();
        long skip = context.getStepContext().getStepExecution().getSkipCount();
        if (skip > 0) {
            log.log(Level.INFO, "Chunk terminado con {0} elementos saltados", skip);
        }
    }

    @Override
    public void afterChunkError(ChunkContext context) {
        log.log(Level.INFO, "ERROR TOTAL en el chunk! Todo el chunk se va a rollback");
    }

    @Override
    public void beforeChunk(ChunkContext arg0) {
        // throw new UnsupportedOperationException("Unimplemented method 'beforeChunk'");
    }
}