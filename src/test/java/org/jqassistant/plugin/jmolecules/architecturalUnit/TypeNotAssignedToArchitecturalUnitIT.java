package org.jqassistant.plugin.jmolecules.architecturalUnit;

import com.buschmais.jqassistant.core.report.api.model.Result;
import com.buschmais.jqassistant.core.rule.api.model.Constraint;
import com.buschmais.jqassistant.core.rule.api.model.RuleException;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import org.jqassistant.plugin.jmolecules.AbstractJMoleculesPluginIT;
import org.jqassistant.plugin.jmolecules.set.hexagonal.default_hexagon.HexagonalApp;
import org.jqassistant.plugin.jmolecules.set.violation.architecturalUnit.typeNotAssignedToArchitecturalUnit.TypeNotAssignedToArchitecturalUnit;
import org.junit.jupiter.api.Test;

import static com.buschmais.jqassistant.plugin.java.test.assertj.TypeDescriptorCondition.typeDescriptor;
import static org.assertj.core.api.Assertions.assertThat;

public class TypeNotAssignedToArchitecturalUnitIT extends AbstractJMoleculesPluginIT {

    @Test
    public void typeNotAssignedToArchitecturalUnitWithViolation() throws RuleException {
        scanClassesAndPackages(TypeNotAssignedToArchitecturalUnit.class);
        Result<Constraint> constraintResult = validateConstraint("jmolecules-architectural-unit:TypeNotAssignedToArchitecturalUnit");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        store.beginTransaction();
        assertThat(constraintResult.getRows().size()).isEqualTo(1);
        TypeDescriptor violatingType = (TypeDescriptor) constraintResult.getRows().get(0).getColumns().get("UnassignedType").getValue();
        assertThat(violatingType).is(typeDescriptor(TypeNotAssignedToArchitecturalUnit.class));
        store.commitTransaction();
    }

    @Test
    public void typeNotAssignedToArchitecturalUnitWithoutViolation() throws RuleException {
        scanClassesAndPackages(HexagonalApp.class);
        Result<Constraint> constraintResult = validateConstraint("jmolecules-architectural-unit:TypeNotAssignedToArchitecturalUnit");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.SUCCESS);
    }
}
