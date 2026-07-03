package org.uteq.evaluacion.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.uteq.evaluacion.repository.MateriaRepository;

@Service
@RequiredArgsConstructor
public class MateriaServices {
    private final MateriaRepository materiaRepository;
}
