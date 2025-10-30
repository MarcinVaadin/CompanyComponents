import type { ComponentDefinition, FigmaNode, ImportMetadata } from '@vaadin/flow-frontend/copilot.js';
import { _registerImporter, _createChildrenDefinitions } from '@vaadin/flow-frontend/copilot.js';

function importer(node: FigmaNode, metadata: ImportMetadata): ComponentDefinition | undefined {
    if (node.properties.type !== 'CompanyTextField') {
        return undefined;
    }

    return {
        tag: 'CompanyTextField',
        props: {
            label: node.properties.label,
            value: node.properties.value,
        },
        children: [],
        javaClass: ' com.example.application.company.ui.component.CompanyTextField',
    };
}

_registerImporter(importer);
