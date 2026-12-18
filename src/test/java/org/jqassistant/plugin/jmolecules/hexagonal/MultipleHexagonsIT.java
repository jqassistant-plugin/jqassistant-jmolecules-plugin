package org.jqassistant.plugin.jmolecules.hexagonal;

import com.buschmais.jqassistant.core.report.api.model.Result;
import com.buschmais.jqassistant.core.report.api.model.Row;
import com.buschmais.jqassistant.core.rule.api.model.Constraint;
import com.buschmais.jqassistant.core.rule.api.model.RuleException;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import org.jqassistant.plugin.jmolecules.AbstractJMoleculesPluginIT;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.MultipleHexagonApp;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonANonApplicationCoreType;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonAPrimaryAdapterType;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonAPrimaryPortType;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonASecondaryAdapterType;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonASecondaryPortType;
import org.junit.jupiter.api.Test;

import java.io.File;

import static com.buschmais.jqassistant.plugin.java.test.assertj.TypeDescriptorCondition.typeDescriptor;
import static org.assertj.core.api.Assertions.assertThat;

public class MultipleHexagonsIT extends AbstractJMoleculesPluginHexagonalIT {

    @Override
    protected File getRuleDirectory() {
        return new File(getClassesDirectory(this.getClass()), "rules/multi-hexagon");
    }

    @Test
    public void illegalAccessToPrimaryPort() throws RuleException {
        scanClassesAndPackages(MultipleHexagonApp.class);
        executeGroup("jmolecules-hexagonal-test:MultiHexagonGroup");
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:IllegalAccessToPrimaryPort");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(1);

        store.beginTransaction();

        Row row = constraintResult.getRows().get(0);
        TypeDescriptor illegalDependentType = (TypeDescriptor) row.getColumns().get("IllegalDependent").getValue();
        TypeDescriptor portType = (TypeDescriptor) row.getColumns().get("Port").getValue();
        assertThat(illegalDependentType).is(typeDescriptor(HexagonASecondaryAdapterType.class));
        assertThat(portType).is(typeDescriptor(HexagonAPrimaryPortType.class));

        store.commitTransaction();
    }

    @Test
    public void illegalAccessToSecondaryPort() throws RuleException {
        scanClassesAndPackages(MultipleHexagonApp.class);
        executeGroup("jmolecules-hexagonal-test:MultiHexagonGroup");
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:IllegalAccessToSecondaryPort");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(1);

        store.beginTransaction();

        Row row = constraintResult.getRows().get(0);
        TypeDescriptor illegalDependentType = (TypeDescriptor) row.getColumns().get("IllegalDependent").getValue();
        TypeDescriptor portType = (TypeDescriptor) row.getColumns().get("Port").getValue();
        assertThat(illegalDependentType).is(typeDescriptor(HexagonAPrimaryAdapterType.class));
        assertThat(portType).is(typeDescriptor(HexagonASecondaryPortType.class));

        store.commitTransaction();
    }

    @Test
    public void adapterMustOnlyBeAccessedBySameAdapter() throws RuleException {
        scanClassesAndPackages(MultipleHexagonApp.class);
        executeGroup("jmolecules-hexagonal-test:MultiHexagonGroup");
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:AdapterMustOnlyBeAccessedBySameAdapter");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(1);

        store.beginTransaction();

        Row row = constraintResult.getRows().get(0);
        TypeDescriptor illegalDependentType = (TypeDescriptor) row.getColumns().get("IllegalDependent").getValue();
        TypeDescriptor portType = (TypeDescriptor) row.getColumns().get("Adapter").getValue();
        assertThat(illegalDependentType).is(typeDescriptor(HexagonASecondaryAdapterType.class));
        assertThat(portType).is(typeDescriptor(HexagonAPrimaryAdapterType.class));

        store.commitTransaction();
    }

    @Test
    public void adapterMustOnlyBeAccessedBySameAdapterType() throws RuleException {
        scanClassesAndPackages(MultipleHexagonApp.class);
        executeGroup("jmolecules-hexagonal-test:MultiHexagonGroup");
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:AdapterMustOnlyBeAccessedBySameAdapterType");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(1);

        store.beginTransaction();

        Row row = constraintResult.getRows().get(0);
        TypeDescriptor illegalDependentType = (TypeDescriptor) row.getColumns().get("IllegalDependent").getValue();
        TypeDescriptor portType = (TypeDescriptor) row.getColumns().get("Adapter").getValue();
        assertThat(illegalDependentType).is(typeDescriptor(HexagonASecondaryAdapterType.class));
        assertThat(portType).is(typeDescriptor(HexagonAPrimaryAdapterType.class));

        store.commitTransaction();
    }

    @Test
    public void applicationCoreMustOnlyDependOnItself() throws RuleException {
        scanClassesAndPackages(MultipleHexagonApp.class);
        executeGroup("jmolecules-hexagonal-test:MultiHexagonGroup");
        Result<Constraint> constraintResult = validateConstraint("jmolecules-hexagonal:ApplicationCoreMustOnlyDependOnItself");
        assertThat(constraintResult.getStatus()).isEqualTo(Result.Status.FAILURE);
        assertThat(constraintResult.getRows().size()).isEqualTo(1);

        store.beginTransaction();

        Row row = constraintResult.getRows().get(0);
        TypeDescriptor illegalDependency = (TypeDescriptor) row.getColumns().get("Dependency").getValue();
        TypeDescriptor coreType = (TypeDescriptor) row.getColumns().get("CoreType").getValue();
        assertThat(illegalDependency).is(typeDescriptor(HexagonANonApplicationCoreType.class));
        assertThat(coreType).is(typeDescriptor(HexagonAPrimaryPortType.class));

        store.commitTransaction();
    }

}
