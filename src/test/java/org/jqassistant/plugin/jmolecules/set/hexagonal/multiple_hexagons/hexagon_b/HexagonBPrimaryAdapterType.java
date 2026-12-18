package org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_b;

import org.jmolecules.architecture.hexagonal.PrimaryAdapter;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a.HexagonASecondaryPortType;

@PrimaryAdapter
public class HexagonBPrimaryAdapterType {

    // This relationship must not be reported by jmolecules-hexagonal:IllegalAccessToSecondaryPort as it is part of another hexagon.
    private HexagonASecondaryPortType secondaryPort;
}
