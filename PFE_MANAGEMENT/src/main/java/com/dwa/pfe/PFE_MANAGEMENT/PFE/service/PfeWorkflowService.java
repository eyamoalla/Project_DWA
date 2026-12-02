package com.dwa.pfe.PFE_MANAGEMENT.PFE.service;

import org.springframework.stereotype.Service;
import com.dwa.pfe.PFE_MANAGEMENT.user.Role;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.PFE;
import java.util.List;
import com.dwa.pfe.PFE_MANAGEMENT.PFE.entity.EtatPFE;

@Service
public class PfeWorkflowService {

    private record Transition(EtatPFE de, EtatPFE vers, Role role) {
    }

    private static final List<Transition> AUTORISEES = List.of(
            new Transition(EtatPFE.DEPOSE, EtatPFE.VALIDE, Role.ADMINISTRATEUR),
            new Transition(EtatPFE.VALIDE, EtatPFE.ENCADRE, Role.ENSEIGNANT),
            new Transition(EtatPFE.ENCADRE, EtatPFE.VALIDE, Role.ENSEIGNANT), // withdrawal
            new Transition(EtatPFE.ENCADRE, EtatPFE.SOUTENANCE_PLANIFIEE, Role.ADMINISTRATEUR),
            new Transition(EtatPFE.SOUTENANCE_PLANIFIEE, EtatPFE.SOUTENU, Role.ADMINISTRATEUR));

    public void changerEtat(PFE pfe, EtatPFE vers, Role role) {
        boolean permis = AUTORISEES.contains(new Transition(pfe.getEtat(), vers, role));
        if (!permis) {
            throw new IllegalStateException(
                    "Transition interdite : " + pfe.getEtat() + " vers " + vers);
        }
        pfe.setEtat(vers);
    }

}