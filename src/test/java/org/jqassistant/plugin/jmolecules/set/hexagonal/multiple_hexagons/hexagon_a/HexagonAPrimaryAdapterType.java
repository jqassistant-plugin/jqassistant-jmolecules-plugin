package org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;

@PrimaryAdapter
public class HexagonAPrimaryAdapterType {

    // This relationship has to be reported by jmolecules-hexagonal:IllegalAccessToSecondaryPort as it is part of the same hexagon.
    private HexagonASecondaryPortType secondaryPort;
}
