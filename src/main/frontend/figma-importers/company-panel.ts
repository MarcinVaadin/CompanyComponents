import type { ComponentDefinition, FigmaNode, ImportMetadata } from '@vaadin/flow-frontend/copilot.js';
import { _registerImporter, _createChildrenDefinitions } from '@vaadin/flow-frontend/copilot.js';

function importer(node: FigmaNode, metadata: ImportMetadata): ComponentDefinition | undefined {
    if (node.properties.type !== 'CompanyPanel') {
        return undefined;
    }

    return {
        tag: 'CompanyPanel',
        props: { },
        children: _createChildrenDefinitions(node, metadata, (n: FigmaNode) => {
            return n.properties.type !== undefined && n.properties.type.toString().startsWith('Company');
        }),
        javaClass: ' com.example.application.company.ui.component.CompanyPanel',
    };
}

_registerImporter(importer);
