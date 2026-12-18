package org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_b;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonAPrimaryAdapterType;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonAPrimaryPortType;

@SecondaryAdapter
public class HexagonBSecondaryAdapterType {

    // This relationship must not be reported by jmolecules-hexagonal:IllegalAccessToPrimaryPort as it is part of another hexagon.
    private HexagonAPrimaryPortType primaryPort;

    // This relationship must not be reported by jmolecules-hexagonal:AdapterMustOnlyBeAccessedBySameAdapter/Type as it is part of another hexagon.
    private HexagonAPrimaryAdapterType primaryAdapter;
}
