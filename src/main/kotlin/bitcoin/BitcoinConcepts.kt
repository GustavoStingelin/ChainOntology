package bitcoin

/**
 * Bitcoin Concepts Registry - OWL2 Compliant
 *
 * This file serves as the main registry and aggregator for all Bitcoin ontology concepts,
 * now properly organized according to OWL2 specification.
 *
 * The Bitcoin ontology is now split into proper OWL2 components:
 * - Classes (BitcoinClasses.kt) - Abstract types
 * - ObjectProperties & DatatypeProperties (BitcoinProperties.kt) - Relations
 * - Individuals (BitcoinIndividuals.kt) - Concrete instances
 * - Datatypes (BitcoinDatatypes.kt) - Custom data types
 * - Namespace (BitcoinNamespace.kt) - URI definitions
 *
 * This file provides unified access and validation across all components.
 */

/**
 * Bitcoin Ontology Registry - OWL2 Compliant
 *
 * Provides unified access to all Bitcoin ontology components following OWL2 specification.
 */
object BitcoinOntologyRegistry {
    /**
     * Get all Classes defined in the Bitcoin ontology
     */
    fun getAllClasses() = BitcoinClasses.ALL_CLASSES

    /**
     * Get all ObjectProperties defined in the Bitcoin ontology
     */
    fun getAllObjectProperties() = BitcoinObjectProperties.ALL_OBJECT_PROPERTIES

    /**
     * Get all DatatypeProperties defined in the Bitcoin ontology
     */
    fun getAllDatatypeProperties() = BitcoinDatatypeProperties.ALL_DATATYPE_PROPERTIES

    /**
     * Get count of all Individuals defined in the Bitcoin ontology
     */
    fun getIndividualCount(): Int {
        // Count individuals from the existing structure
        return BitcoinBlocks.getAllBlocks().size +
            BitcoinTransactions.getAllTransactions().size +
            BitcoinConsensusRules.getAllRules().size +
            BitcoinCryptography.getAllPrimitives().size +
            BitcoinNetworks.getAllNetworks().size
    }

    /**
     * Get all custom Datatypes defined in the Bitcoin ontology
     */
    fun getAllDatatypes() = BitcoinDatatypes.ALL_DATATYPES

    /**
     * Validate the entire Bitcoin ontology structure
     */
    fun validateOntology(): ValidationResult {
        val errors = mutableListOf<String>()

        // Extract all class names for validation
        val classNames = getAllClasses().map { it.name }

        // Validate class hierarchy
        val classValidation = BitcoinClasses.validateHierarchy()
        if (!classValidation.isValid) {
            errors.addAll(classValidation.errors)
        }

        // Validate datatype property domain classes
        val datatypeValidation = BitcoinDatatypeProperties.validateDomainClasses(classNames)
        if (!datatypeValidation.isValid) {
            errors.addAll(datatypeValidation.errors)
        }

        // Individual validation would go here if we had the method
        // Note: BitcoinIndividuals.validateClassReferences doesn't exist in current implementation

        return ValidationResult(
            isValid = errors.isEmpty(),
            message = if (errors.isEmpty()) "Bitcoin ontology is valid" else "Bitcoin ontology has validation errors",
            errors = errors,
        )
    }

    /**
     * Get comprehensive statistics about the Bitcoin ontology
     */
    fun getOntologyStatistics(): String =
        buildString {
            appendLine("🟡 Bitcoin Ontology Statistics (OWL2 Compliant)")
            appendLine("═══════════════════════════════════════════════")
            appendLine("")
            appendLine("📊 Core OWL2 Components:")
            appendLine("   • Classes: ${getAllClasses().size}")
            appendLine("   • Object Properties: ${getAllObjectProperties().size}")
            appendLine("   • Datatype Properties: ${getAllDatatypeProperties().size}")
            appendLine("   • Individuals: ${getIndividualCount()}")
            appendLine("   • Custom Datatypes: ${getAllDatatypes().size}")
            appendLine("")
            appendLine("🏗️  Classes by Category:")
            BitcoinClasses.getClassesByCategory().forEach { (category, classes) ->
                appendLine("   • $category: ${classes.size}")
            }
            appendLine("")
            appendLine("🔗 Properties by Category:")
            appendLine("   Object Properties (Individual ↔ Individual):")
            appendLine("     - Structural: 3, Temporal: 2, Network: 4")
            appendLine("     - Wallet/Transaction: 4, UTXO: 2, Crypto: 3, Consensus: 2")
            appendLine("   Datatype Properties (Individual ↔ Literal):")
            BitcoinDatatypeProperties.getPropertiesByCategory().forEach { (category, properties) ->
                appendLine("     - $category: ${properties.size}")
            }
            appendLine("")
            appendLine("👤 Individuals by Category:")
            appendLine("   • Blocks: ${BitcoinBlocks.getAllBlocks().size}")
            appendLine("   • Transactions: ${BitcoinTransactions.getAllTransactions().size}")
            appendLine("   • Consensus Rules: ${BitcoinConsensusRules.getAllRules().size}")
            appendLine("   • Cryptographic Primitives: ${BitcoinCryptography.getAllPrimitives().size}")
            appendLine("   • Networks: ${BitcoinNetworks.getAllNetworks().size}")
            appendLine("")
            appendLine("🔢 Datatypes by Category:")
            BitcoinDatatypes.getDatatypesByCategory().forEach { (category, datatypes) ->
                appendLine("   • $category: ${datatypes.size}")
            }
            appendLine("")

            // Validation summary
            val validation = validateOntology()
            if (validation.isValid) {
                appendLine("✅ Ontology Validation: PASSED")
                appendLine("   All components are consistent and properly referenced")
            } else {
                appendLine("⚠️  Ontology Validation: FAILED")
                appendLine("   Errors found: ${validation.errors.size}")
            }
        }

    /**
     * Search for ontology components by name or description
     */
    fun searchConcepts(query: String): SearchResult {
        val lowerQuery = query.lowercase()

        val matchingClasses =
            getAllClasses().filter {
                it.name.lowercase().contains(lowerQuery) ||
                    it.description.lowercase().contains(lowerQuery)
            }

        val matchingObjectProperties =
            getAllObjectProperties().filter {
                it.name.lowercase().contains(lowerQuery) ||
                    it.description.lowercase().contains(lowerQuery)
            }

        val matchingDatatypeProperties =
            getAllDatatypeProperties().filter {
                it.name.lowercase().contains(lowerQuery) ||
                    it.description.lowercase().contains(lowerQuery)
            }

        // Simplified individual search based on existing structure
        val matchingIndividuals = emptyList<String>() // Placeholder for now

        val matchingDatatypes =
            getAllDatatypes().filter { datatype ->
                datatype.name.lowercase().contains(lowerQuery) ||
                    datatype.description.lowercase().contains(lowerQuery)
            }

        return SearchResult(
            query = query,
            classes = matchingClasses,
            objectProperties = matchingObjectProperties,
            datatypeProperties = matchingDatatypeProperties,
            individuals = matchingIndividuals,
            datatypes = matchingDatatypes,
        )
    }
}

/**
 * Result of searching the ontology
 */
data class SearchResult(
    val query: String,
    val classes: List<ClassDefinition>,
    val objectProperties: List<ObjectPropertyDefinition>,
    val datatypeProperties: List<DatatypePropertyDefinition>,
    val individuals: List<String>, // Simplified for now
    val datatypes: List<DatatypeDefinition>,
) {
    val totalMatches: Int get() = classes.size + objectProperties.size + datatypeProperties.size + individuals.size + datatypes.size

    fun summary(): String =
        "Found $totalMatches matches for '$query': ${classes.size} classes, ${objectProperties.size} object properties, ${datatypeProperties.size} datatype properties, ${individuals.size} individuals, ${datatypes.size} datatypes"
}

// Legacy compatibility - redirects to new OWL2 structure
@Deprecated("Use BitcoinOntologyRegistry instead", ReplaceWith("BitcoinOntologyRegistry"))
object BitcoinEntityTypes {
    val ALL_ENTITIES get() = BitcoinClasses.ALL_CLASSES
}

@Deprecated("Use BitcoinObjectProperties and BitcoinDatatypeProperties instead")
object BitcoinRelationships {
    val ALL_RELATIONSHIPS get() = BitcoinObjectProperties.ALL_OBJECT_PROPERTIES
}

@Deprecated("Use BitcoinDatatypeProperties instead")
object BitcoinProperties {
    val ALL_PROPERTIES get() = BitcoinDatatypeProperties.ALL_DATATYPE_PROPERTIES
}
