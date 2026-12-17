package org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_a;

import org.jmolecules.architecture.hexagonal.Application;
import org.jmolecules.architecture.hexagonal.PrimaryPort;
import org.jqassistant.plugin.jmolecules.set.hexagonal.multiple_hexagons.hexagon_b.HexagonBSecondaryAdapterType;

@Application
@PrimaryPort
public class HexagonAPrimaryPortType {

    // This relationship has to be reported by jmolecules-hexagonal:ApplicationCoreMustOnlyDependOnItself as it is part of the same hexagon.
    private HexagonANonApplicationCoreType externalType;

    // This relationship must not be reported by jmolecules-hexagonal:ApplicationCoreMustOnlyDependOnItself as it is part of another hexagon.
    private HexagonBSecondaryAdapterType secondaryAdapter;
}
