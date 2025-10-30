import type { ComponentDefinition, FigmaNode, ImportMetadata } from '@vaadin/flow-frontend/copilot.js';
import { _registerImporter, _createChildrenDefinitions } from '@vaadin/flow-frontend/copilot.js';

function importer(node: FigmaNode, metadata: ImportMetadata): ComponentDefinition | undefined {
    if (node.properties.type !== 'CompanyButton') {
        return undefined;
    }

    return {
        tag: 'CompanyButton',
        props: {
            text: node.properties.label,
            variant: node.properties.Variant,
        },
        children: [],
        javaClass: ' com.example.application.company.ui.component.CompanyButton',
    };
}

_registerImporter(importer);
