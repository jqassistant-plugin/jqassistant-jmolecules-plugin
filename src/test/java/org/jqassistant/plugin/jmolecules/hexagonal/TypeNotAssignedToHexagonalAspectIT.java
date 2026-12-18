package org.jqassistant.plugin.jmolecules.hexagonal;

import com.buschmais.jqassistant.core.report.api.model.Result;
import com.buschmais.jqassistant.core.report.api.model.Row;
import com.buschmais.jqassistant.core.rule.api.model.Constraint;
import com.buschmais.jqassistant.core.rule.api.model.RuleException;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import org.jqassistant.plugin.jmolecules.AbstractJMoleculesPluginIT;
import org.jqassistant.plugin.jmolecules.set.hexagonal.hexagon_with_all_hexagonal_aspects.HexagonalAppWithAllAspects;
import org.jqassistant.plugin.jmolecules.set.violation.hexagonal1.typeNotAssignedToHexagonalAspect.TypeNotAssignedToHexagonalAspect;
import org.junit.jupiter.api.Test;

import static com.buschmais.jqassistant.plugin.java.test.assertj.TypeDescriptorCondition.typeDescriptor;
import static org.assertj.core.api.Assertions.assertThat;

public class TypeNotAssignedToHexagonalAspectIT extends AbstractJMoleculesPluginIT {

    @Test
    public void typeNotAssignedToHexagonalAspectWithActualViolation() throws RuleException {
        scanClassesAndPackages(TypeNotAssignedToHexagonalAspect.class);
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:TypeNotAssignedToHexagonalAspect");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(2);
        store.beginTransaction();

        Row rowWithActualType = constraintResult.getRows().get(0);
        TypeDescriptor violatingType = (TypeDescriptor) rowWithActualType.getColumns().get("UnassignedHexagonalType").getValue();
        assertThat(violatingType).is(typeDescriptor(TypeNotAssignedToHexagonalAspect.class));

        Row withWithPackageInfo = constraintResult.getRows().get(1);
        TypeDescriptor packageInfo = (TypeDescriptor) withWithPackageInfo.getColumns().get("UnassignedHexagonalType").getValue();
        assertThat(packageInfo.getName()).isEqualTo("package-info");

        store.commitTransaction();
    }

    @Test
    public void typeNotAssignedToHexagonalAspectWithDefaultViolation() throws RuleException {
        scanClassesAndPackages(HexagonalAppWithAllAspects.class);
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:TypeNotAssignedToHexagonalAspect");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(2);
        store.beginTransaction();

        Row rowWithAppType = constraintResult.getRows().get(0);
        TypeDescriptor violatingType = (TypeDescriptor) rowWithAppType.getColumns().get("UnassignedHexagonalType").getValue();
        assertThat(violatingType).is(typeDescriptor(HexagonalAppWithAllAspects.class));

        Row withWithPackageInfo = constraintResult.getRows().get(1);
        TypeDescriptor packageInfo = (TypeDescriptor) withWithPackageInfo.getColumns().get("UnassignedHexagonalType").getValue();
        assertThat(packageInfo.getName()).isEqualTo("package-info");

        store.commitTransaction();
    }
}
