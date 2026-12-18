package org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a;

import org.jmolecules.architecture.hexagonal.SecondaryAdapter;

@SecondaryAdapter
public class HexagonASecondaryAdapterType {

    // This relationship has to be reported by jmolecules-hexagonal:IllegalAccessToPrimaryPort as it is part of the same hexagon.
    private HexagonAPrimaryPortType primaryPort;

    // This relationship has to be reported by jmolecules-hexagonal:AdapterMustOnlyBeAccessedBySameAdapter/Type as it is part of the same hexagon.
    private HexagonAPrimaryAdapterType primaryAdapter;
}
