package bitcoin

/**
 * Bitcoin Ontology Structure
 *
 * This file defines the organized structure of the Bitcoin ontology,
 * separating different aspects into clear, manageable components.
 */

import org.apache.jena.ontology.DatatypeProperty
import org.apache.jena.ontology.ObjectProperty
import org.apache.jena.ontology.OntClass

/**
 * Core Bitcoin entity classes organized by domain
 */
data class BitcoinEntityClasses(
    // Fundamental blockchain components
    val blockchain: OntClass,
    val block: OntClass,
    val transaction: OntClass,
    val address: OntClass,
    val utxo: OntClass,
    // Network infrastructure
    val mining: OntClass,
    val node: OntClass,
    val wallet: OntClass,
    val script: OntClass,
    val transactionInput: OntClass,
    val transactionOutput: OntClass,
    val outpoint: OntClass,
    val scriptPubKey: OntClass,
    // Protocol and governance
    val consensusRule: OntClass,
    val cryptography: OntClass,
    val network: OntClass,
) {
    /**
     * Get all core entity classes as a list for iteration
     */
    fun getAllClasses(): List<OntClass?> =
        listOf(
            blockchain,
            block,
            transaction,
            address,
            utxo,
            mining,
            node,
            wallet,
            script,
            transactionInput,
            transactionOutput,
            outpoint,
            scriptPubKey,
            consensusRule,
            cryptography,
            network,
        )

    /**
     * Get blockchain-specific classes
     */
    fun getBlockchainClasses(): List<OntClass> = listOf(blockchain, block, transaction, address, utxo, transactionInput, transactionOutput)

    /**
     * Get infrastructure classes
     */
    fun getInfrastructureClasses(): List<OntClass> = listOf(mining, node, wallet, script, scriptPubKey)

    /**
     * Get protocol classes
     */
    fun getProtocolClasses(): List<OntClass> = listOf(consensusRule, cryptography, network)
}

/**
 * Bitcoin relationships (object properties) organized by purpose
 */
data class BitcoinRelationshipProperties(
    // Structural relationships - how things are organized
    val contains: ObjectProperty, // Generic containment across entities
    val follows: ObjectProperty, // Block follows Block
    val has: ObjectProperty, // Generic composition/attachment relation
    // Behavioral relationships - what entities do
    val validates: ObjectProperty, // Node validates Transaction
    val mines: ObjectProperty, // Node mines Block
    val broadcasts: ObjectProperty, // Node broadcasts Transaction
    val signs: ObjectProperty, // Wallet signs Transaction
    // Security relationships - how things are protected
    val secures: ObjectProperty, // Cryptography secures entities
    val verifies: ObjectProperty, // Generic verification relationship
    // Ownership and belonging
    val belongsTo: ObjectProperty, // Generic ownership
    val implements: ObjectProperty, // Implementation relationship
    // New critical relationships
    val sendsTo: ObjectProperty, // Transaction sends to Address
    val controls: ObjectProperty, // Wallet controls Address
    val connectsTo: ObjectProperty, // Node connects to Network
    val createsUTXO: ObjectProperty, // TransactionOutput creates UTXO
    val spendsFrom: ObjectProperty, // TransactionInput spends from Address
    val appliesTo: ObjectProperty, // ConsensusRule applies to Network
    val references: ObjectProperty, // Outpoint references TransactionOutput
) {
    /**
     * Get all relationship properties as a list
     */
    fun getAllRelationships(): List<ObjectProperty?> =
        listOf(
            contains,
            follows,
            has,
            validates,
            mines,
            broadcasts,
            signs,
            secures,
            verifies,
            belongsTo,
            implements,
            sendsTo,
            controls,
            connectsTo,
            createsUTXO,
            spendsFrom,
            appliesTo,
            references,
        )

    /**
     * Get structural relationships
     */
    fun getStructuralRelationships(): List<ObjectProperty> = listOf(contains, follows, has)

    /**
     * Get behavioral relationships
     */
    fun getBehavioralRelationships(): List<ObjectProperty> = listOf(validates, mines, broadcasts, signs)

    /**
     * Get security relationships
     */
    fun getSecurityRelationships(): List<ObjectProperty> = listOf(secures, verifies)
}

/**
 * Bitcoin attributes (datatype properties) organized by data type
 */
data class BitcoinAttributeProperties(
    // Cryptographic identifiers
    val hash: DatatypeProperty, // SHA-256 hashes
    val merkleRoot: DatatypeProperty, // Merkle tree root hash
    val previousBlockHash: DatatypeProperty, // Previous block hash
    // Numerical measurements
    val height: DatatypeProperty, // Block height (integer)
    val difficulty: DatatypeProperty, // Mining difficulty (double)
    val value: DatatypeProperty, // Bitcoin amounts (decimal)
    val nonce: DatatypeProperty, // Proof-of-work nonce (integer)
    val version: DatatypeProperty, // Protocol versions (integer)
    val transactionCount: DatatypeProperty, // Number of transactions in block
    val blockSize: DatatypeProperty, // Block size in bytes
    val lockTime: DatatypeProperty, // Transaction lock time
    val inputCount: DatatypeProperty, // Number of transaction inputs
    val outputCount: DatatypeProperty, // Number of transaction outputs
    val fee: DatatypeProperty, // Transaction fee
    val confirmations: DatatypeProperty, // UTXO confirmations
    // Time-based attributes
    val timestamp: DatatypeProperty, // Creation timestamps (datetime)
    // Boolean attributes
    val spendable: DatatypeProperty, // Whether UTXO is spendable
    // Address attributes
    val addressType: DatatypeProperty, // Address format type
    val publicKey: DatatypeProperty, // Public key for address
) {
    /**
     * Get all attribute properties as a list
     */
    fun getAllAttributes(): List<DatatypeProperty?> =
        listOf(
            hash,
            merkleRoot,
            previousBlockHash,
            height,
            difficulty,
            value,
            nonce,
            version,
            transactionCount,
            blockSize,
            lockTime,
            inputCount,
            outputCount,
            fee,
            confirmations,
            timestamp,
            spendable,
            addressType,
            publicKey,
        )

    /**
     * Get cryptographic attributes
     */
    fun getCryptographicAttributes(): List<DatatypeProperty> = listOf(hash, merkleRoot, previousBlockHash, publicKey)

    /**
     * Get numerical attributes
     */
    fun getNumericalAttributes(): List<DatatypeProperty> = listOf(height, difficulty, value, nonce, version, transactionCount, blockSize, lockTime, inputCount, outputCount, fee, confirmations)

    /**
     * Get temporal attributes
     */
    fun getTemporalAttributes(): List<DatatypeProperty> = listOf(timestamp)

    /**
     * Get boolean attributes
     */
    fun getBooleanAttributes(): List<DatatypeProperty> = listOf(spendable)

    /**
     * Get string attributes
     */
    fun getStringAttributes(): List<DatatypeProperty> = listOf(addressType)
}

/**
 * Complete Bitcoin ontology structure containing all components
 */
data class BitcoinOntologyStructure(
    val entities: BitcoinEntityClasses,
    val relationships: BitcoinRelationshipProperties,
    val attributes: BitcoinAttributeProperties,
) {
    /**
     * Validate that the ontology structure is complete
     */
    fun validate(): ValidationResult {
        val issues = mutableListOf<String>()

        // Check that all entities have non-null classes
        if (entities.getAllClasses().any { it == null }) {
            issues.add("Some entity classes are null")
        }

        // Check that all relationships are defined
        if (relationships.getAllRelationships().any { it == null }) {
            issues.add("Some relationship properties are null")
        }

        // Check that all attributes are defined
        if (attributes.getAllAttributes().any { it == null }) {
            issues.add("Some attribute properties are null")
        }

        return if (issues.isEmpty()) {
            ValidationResult.Success("Bitcoin ontology structure is valid")
        } else {
            ValidationResult.Failure(issues)
        }
    }

    /**
     * Get statistics about the ontology structure
     */
    fun getStatistics(): OntologyStatistics =
        OntologyStatistics(
            entityCount = entities.getAllClasses().size,
            relationshipCount = relationships.getAllRelationships().size,
            attributeCount = attributes.getAllAttributes().size,
        )
}

/**
 * Result of ontology validation
 */
sealed class ValidationResult(
    val message: String,
) {
    class Success(
        message: String,
    ) : ValidationResult(message)

    class Failure(
        val issues: List<String>,
    ) : ValidationResult("Validation failed: ${issues.joinToString(", ")}")

    val isValid: Boolean get() = this is Success
}

/**
 * Statistics about the ontology structure
 */
data class OntologyStatistics(
    val entityCount: Int,
    val relationshipCount: Int,
    val attributeCount: Int,
) {
    val totalElements: Int get() = entityCount + relationshipCount + attributeCount

    override fun toString(): String =
        """
        |Ontology Statistics:
        |  - Entities: $entityCount
        |  - Relationships: $relationshipCount  
        |  - Attributes: $attributeCount
        |  - Total Elements: $totalElements
        """.trimMargin()
}
