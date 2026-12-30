package org.jqassistant.plugin.jmolecules.architecturalUnit;

import com.buschmais.jqassistant.core.report.api.model.Result;
import com.buschmais.jqassistant.core.report.api.model.Row;
import com.buschmais.jqassistant.core.rule.api.model.Constraint;
import com.buschmais.jqassistant.core.rule.api.model.RuleException;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import org.jqassistant.plugin.jmolecules.AbstractJMoleculesPluginIT;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.MultipleHexagonApp;
import org.jqassistant.plugin.jmolecules.set.violation.architecturalUnit.typeAssignedToMultipleArchitecturalUnits.parent.TypeOfParentArchitecturalUnit;
import org.jqassistant.plugin.jmolecules.set.violation.architecturalUnit.typeAssignedToMultipleArchitecturalUnits.parent.child.TypeAssignedToMultipleArchitecturalUnits;
import org.junit.jupiter.api.Test;

import static com.buschmais.jqassistant.plugin.java.test.assertj.TypeDescriptorCondition.typeDescriptor;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.list;

public class TypeAssignedToMultipleArchitecturalUnitsIT extends AbstractJMoleculesPluginIT {

    @Test
    public void typeAssignedToMultipleArchitecturalUnitsWithViolation() throws RuleException {
        scanClassesAndPackages(TypeOfParentArchitecturalUnit.class);
        Result<Constraint> constraintResult = validateConstraint("jmolecules-architectural-unit:TypeAssignedToMultipleArchitecturalUnits");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        store.beginTransaction();
        assertThat(constraintResult.getRows().size()).isEqualTo(2);

        Row rowWithActualType = constraintResult.getRows().get(0);
        TypeDescriptor violatingType = (TypeDescriptor) rowWithActualType.getColumns().get("AssignedJavaType").getValue();
        assertThat(violatingType).is(typeDescriptor(TypeAssignedToMultipleArchitecturalUnits.class));
        assertArchitecturalUnitAttributes(rowWithActualType);

        Row rowWithPackageInfo = constraintResult.getRows().get(1);
        TypeDescriptor packageInfo = (TypeDescriptor) rowWithPackageInfo.getColumns().get("AssignedJavaType").getValue();
        assertThat(packageInfo.getName()).isEqualTo("package-info");
        assertArchitecturalUnitAttributes(rowWithPackageInfo);

        store.commitTransaction();
    }

    @Test
    public void typeAssignedToMultipleArchitecturalUnitsWithoutViolation() throws RuleException {
        scanClassesAndPackages(MultipleHexagonApp.class);
        Result<Constraint> constraintResult = validateConstraint("jmolecules-architectural-unit:TypeAssignedToMultipleArchitecturalUnits");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.SUCCESS);
    }

    private void assertArchitecturalUnitAttributes(Row row) {
        assertThat(row.getColumns().get("ArchitecturalUnits").getValue()).asInstanceOf(list(String.class))
                .containsExactlyInAnyOrder(TypeOfParentArchitecturalUnit.class.getPackageName(), TypeAssignedToMultipleArchitecturalUnits.class.getPackageName());
    }
}
