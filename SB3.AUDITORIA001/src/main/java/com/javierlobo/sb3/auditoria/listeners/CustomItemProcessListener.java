// CustomItemProcessListener.java (captura excepciones que no sean skipped)
package com.javierlobo.sb3.auditoria.listeners;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.ItemProcessListener;
import com.javierlobo.sb3.auditoria.domain.dtos.PersonasDto;

public class CustomItemProcessListener implements ItemProcessListener<PersonasDto, PersonasDto> {

    private static final Logger log = Logger.getLogger(CustomItemProcessListener.class.getName());

    @Override
    public void onProcessError(PersonasDto item, Exception e) {
        log.log(Level.INFO, "ERROR GRAVE en processor (no se puede skip) → {0}", item);
        e.printStackTrace();
    }

    @Override
    public void afterProcess(PersonasDto arg0, PersonasDto arg1) {
        // throw new UnsupportedOperationException("Unimplemented method 'afterProcess'");
    }

    @Override
    public void beforeProcess(PersonasDto arg0) {
        // throw new UnsupportedOperationException("Unimplemented method 'beforeProcess'");
    }
}