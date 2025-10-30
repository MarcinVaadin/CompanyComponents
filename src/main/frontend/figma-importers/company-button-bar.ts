import type { ComponentDefinition, FigmaNode, ImportMetadata } from '@vaadin/flow-frontend/copilot.js';
import { _registerImporter, _createChildrenDefinitions } from '@vaadin/flow-frontend/copilot.js';

function importer(node: FigmaNode, metadata: ImportMetadata): ComponentDefinition | undefined {
    if (node.properties.type !== 'CompanyButtonBar') {
        return undefined;
    }

    return {
        tag: 'CompanyButtonBar',
        props: {
            left: _createChildrenDefinitions(node, metadata, (n: FigmaNode) => {
                return n.parent?.name === 'Left';
            }),
            right: _createChildrenDefinitions(node, metadata, (n: FigmaNode) => {
                return n.parent?.name === 'Right';
            }),
        },
        children: [],
        javaClass: ' com.example.application.company.ui.component.CompanyButtonBar',
    };
}

_registerImporter(importer);
