package org.jqassistant.plugin.jmolecules.hexagonal;

import org.jqassistant.plugin.jmolecules.AbstractJMoleculesPluginIT;

import java.io.File;

public abstract class AbstractJMoleculesPluginHexagonalIT extends AbstractJMoleculesPluginIT {

    @Override
    protected File getRuleDirectory() {
        return new File(getClassesDirectory(this.getClass()), "rules/single-hexagon");
    }
}
