package org.jqassistant.plugin.jmolecules.hexagonal;

import com.buschmais.jqassistant.core.report.api.model.Result;
import com.buschmais.jqassistant.core.report.api.model.Row;
import com.buschmais.jqassistant.core.rule.api.model.Concept;
import com.buschmais.jqassistant.core.rule.api.model.RuleException;
import com.buschmais.jqassistant.plugin.java.api.model.TypeDescriptor;
import org.jqassistant.plugin.jmolecules.AbstractJMoleculesPluginIT;
import org.jqassistant.plugin.jmolecules.set.hexagonal.hexagon_with_overridden_attributes.HexagonTypeA;
import org.jqassistant.plugin.jmolecules.set.hexagonal.hexagon_with_overridden_attributes.HexagonTypeB;
import org.jqassistant.plugin.jmolecules.set.hexagonal.split_hexagon.part_a.ApplicationCoreTypeA;
import org.jqassistant.plugin.jmolecules.set.hexagonal.split_hexagon.part_b.ApplicationCoreTypeB;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.buschmais.jqassistant.plugin.java.test.assertj.TypeDescriptorCondition.typeDescriptor;
import static org.assertj.core.api.Assertions.assertThat;

public class HexagonIdentificationIT extends AbstractJMoleculesPluginIT {

    @Test
    public void hexagonPackageWithOverriddenAttributes() throws RuleException {
        scanClassesAndPackages(HexagonTypeA.class);
        Result<Concept> conceptResult = applyConcept("jmolecules-hexagonal:HexagonPackage");
        List<Row> resultRows = conceptResult.getRows();
        store.beginTransaction();
        assertThat(conceptResult.getStatus()).isEqualTo(Result.Status.SUCCESS);
        assertThat(resultRows.size()).isEqualTo(4);
        List<String> hexagonIds = resultRows.stream()
                .map(r -> r.getColumns().get("Hexagon").getLabel())
                .collect(Collectors.toList());
        List<String> hexagonNames = resultRows.stream()
                .map(r -> r.getColumns().get("HexagonName").getLabel())
                .collect(Collectors.toList());
        List<TypeDescriptor> hexagonTypes = resultRows.stream()
                .map(r -> (TypeDescriptor) r.getColumns().get("HexagonalType").getValue())
                .collect(Collectors.toList());
        assertConceptResults(hexagonIds, hexagonNames, hexagonTypes);
        assertHexagonAttributesInResultGraph();
        store.commitTransaction();
    }

    @Test
    public void hexagon() throws RuleException {
        scanClassesAndPackages(HexagonTypeA.class);
        Result<Concept> conceptResult = applyConcept("jmolecules-hexagonal:Hexagon");
        List<Row> resultRows = conceptResult.getRows();
        store.beginTransaction();
        assertThat(conceptResult.getStatus()).isEqualTo(Result.Status.SUCCESS);
        assertThat(resultRows.size()).isEqualTo(4);
        List<String> hexagonIds = resultRows.stream()
                .map(r -> r.getColumns().get("Hexagon").getLabel())
                .collect(Collectors.toList());
        List<String> hexagonNames = resultRows.stream()
                .map(r -> r.getColumns().get("HexagonName").getLabel())
                .collect(Collectors.toList());
        List<TypeDescriptor> hexagonTypes = resultRows.stream()
                .map(r -> (TypeDescriptor) r.getColumns().get("HexagonalType").getValue())
                .collect(Collectors.toList());
        assertConceptResults(hexagonIds, hexagonNames, hexagonTypes);
        assertHexagonAttributesInResultGraph();
        store.commitTransaction();
    }

    @Test
    public void architecturalUnit() throws RuleException {
        scanClassesAndPackages(HexagonTypeA.class);
        Result<Concept> conceptResult = applyConcept("jmolecules-architectural-unit:ArchitecturalUnit");
        List<Row> resultRows = conceptResult.getRows();
        store.beginTransaction();
        assertThat(conceptResult.getStatus()).isEqualTo(Result.Status.SUCCESS);
        assertThat(resultRows.size()).isEqualTo(4);
        List<String> architecturalUnitIds = resultRows.stream()
                .map(r -> r.getColumns().get("ArchitecturalUnit").getLabel())
                .collect(Collectors.toList());
        List<String> architecturalUnitNames = resultRows.stream()
                .map(r -> r.getColumns().get("ArchitecturalUnitName").getLabel())
                .collect(Collectors.toList());
        List<TypeDescriptor> architecturalUnitTypes = resultRows.stream()
                .map(r -> (TypeDescriptor) r.getColumns().get("ArchitecturalUnitType").getValue())
                .collect(Collectors.toList());
        assertConceptResults(architecturalUnitIds,  architecturalUnitNames, architecturalUnitTypes);
        assertHexagonAttributesInResultGraph();
        store.commitTransaction();
    }

    private void assertConceptResults(List<String> ids, List<String> names, List<TypeDescriptor> types) {
        assertThat(ids).containsOnly("overridden id");
        assertThat(names).containsOnly("overridden name");
        assertThat(types).haveExactly(1, typeDescriptor(HexagonTypeA.class));
        assertThat(types).haveExactly(1, typeDescriptor(HexagonTypeA.InnerClassOfHexagonTypeA.class));
        assertThat(types).haveExactly(1, typeDescriptor(HexagonTypeB.class));
        assertThat(types.get(3).getName()).isEqualTo("package-info");
    }

    private void assertHexagonAttributesInResultGraph() {
        List<Map<String, Object>> hexagons = query("MATCH (h:JMolecules:Architecture:ArchitecturalUnit:Hexagonal:Hexagon) RETURN h.id AS id, h.name AS name, h.description AS description").getRows();
        assertThat(hexagons).hasSize(1);
        assertThat(hexagons.get(0).get("id")).isEqualTo("overridden id");
        assertThat(hexagons.get(0).get("name")).isEqualTo("overridden name");
        assertThat(hexagons.get(0).get("description")).isEqualTo("overridden description");

        List<TypeDescriptor> typesOfHexagon = query("MATCH (:JMolecules:Architecture:ArchitecturalUnit:Hexagonal:Hexagon)-[:CONTAINS]->(t:Java:Type) RETURN t ORDER BY t.fqn").getColumn("t");
        assertThat(typesOfHexagon).hasSize(4);
        assertThat(typesOfHexagon).haveExactly(1, typeDescriptor(HexagonTypeA.class));
        assertThat(typesOfHexagon).haveExactly(1, typeDescriptor(HexagonTypeA.InnerClassOfHexagonTypeA.class));
        assertThat(typesOfHexagon).haveExactly(1, typeDescriptor(HexagonTypeB.class));
        assertThat(typesOfHexagon.get(3).getName()).isEqualTo("package-info");
    }

    @Test
    public void splitHexagon() throws RuleException {
        scanClassesAndPackages(ApplicationCoreTypeA.class);
        scanClassesAndPackages(ApplicationCoreTypeB.class);
        Result<Concept> conceptResult = applyConcept("jmolecules-hexagonal:Hexagon");
        final List<Row> resultRows = conceptResult.getRows();
        store.beginTransaction();
        assertThat(conceptResult.getStatus()).isEqualTo(Result.Status.SUCCESS);
        assertThat(resultRows).hasSize(4); // The two actual types and the two package-info files
        final List<String> hexagonIds = query("MATCH (hexagon:JMolecules:Architecture:ArchitecturalUnit:Hexagonal:Hexagon {id: \"split_hexagon\"}) RETURN hexagon.id").getColumn("hexagon.id");
        // TODO FIXME: This fails, because there are two nodes in the graph having the same ID. See https://github.com/jqassistant-plugin/jqassistant-jmolecules-plugin/issues/60
        assertThat(hexagonIds).containsExactly("split_hexagon");
        store.commitTransaction();
    }
}
