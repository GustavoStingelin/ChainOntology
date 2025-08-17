package bitcoin

/**
 * Bitcoin Ontology - Human-Readable Knowledge Graph
 *
 * This class creates a comprehensive Bitcoin knowledge graph that's organized
 * for maximum human understanding. Instead of technical jargon and monolithic
 * code, it uses clear concepts, well-documented relationships, and real examples.
 *
 * Architecture:
 * - BitcoinConcepts: Defines what Bitcoin entities are in plain English
 * - bitcoin.BitcoinOntologyStructure: Organizes how entities relate to each other
 * - BitcoinIndividuals: Provides concrete examples (Genesis Block, etc.)
 * - Clean separation of concerns for maintainability
 */

import ontology.DatatypePropertyBuilder
import ontology.addRestriction
import ontology.classCount
import ontology.createClass
import ontology.createDatatypeProperty
import ontology.createIndividual
import ontology.createObjectProperty
import ontology.datatypePropertyCount
import ontology.executeAsk
import ontology.executeConstruct
import ontology.individualCount
import ontology.objectPropertyCount
import ontology.query
import ontology.restrictions
import ontology.take
import org.apache.jena.ontology.OntClass
import org.apache.jena.ontology.OntModel
import org.apache.jena.ontology.OntModelSpec
import org.apache.jena.rdf.model.Model
import org.apache.jena.rdf.model.ModelFactory
import org.apache.jena.vocabulary.OWL
import org.apache.jena.vocabulary.RDF
import org.apache.jena.vocabulary.RDFS
import org.apache.jena.vocabulary.XSD
import java.io.FileOutputStream

/**
 * Main Bitcoin Ontology class that creates and manages a comprehensive
 * Bitcoin knowledge graph using Apache Jena OWL ontologies.
 *
 * This class coordinates the creation of:
 * - Bitcoin entity classes (blocks, transactions, addresses, etc.)
 * - Relationships between entities (contains, follows, validates, etc.)
 * - Attributes of entities (hashes, timestamps, values, etc.)
 * - Real-world Bitcoin examples (Genesis Block, famous transactions, etc.)
 */
class BitcoinOntology {
    // The Apache Jena model that holds our ontology
    private val model: OntModel = ModelFactory.createOntologyModel(OntModelSpec.OWL_MEM_MICRO_RULE_INF)

    // The structured components of our Bitcoin ontology
    private val structure: BitcoinOntologyStructure

    // Factory for creating Bitcoin individuals (real-world examples)
    private val individualFactory: BitcoinIndividualFactory

    // Container for all created Bitcoin individuals
    private val individuals: BitcoinIndividualSet

    init {
        initializeOntology()
        structure = createBitcoinOntologyStructure()
        defineOntologyConstraints()
        individualFactory = BitcoinIndividualFactory(model, structure)
        individuals = individualFactory.createAllIndividuals()
        establishIndividualRelationships()
    }

    /**
     * Initialize the complete Bitcoin ontology in logical order:
     * 1. Set up namespaces and prefixes
     */
    private fun initializeOntology() {
        setupNamespacesAndPrefixes()
    }

    /**
     * Set up standard ontology namespaces and prefixes for better readability
     */
    private fun setupNamespacesAndPrefixes() {
        model.setNsPrefix(BitcoinNamespace.PREFIX, BitcoinNamespace.URI)
        model.setNsPrefix("owl", OWL.NS)
        model.setNsPrefix("rdf", RDF.uri)
        model.setNsPrefix("rdfs", RDFS.uri)
        model.setNsPrefix("xsd", XSD.NS)
    }

    /**
     * Create the complete Bitcoin ontology structure with all components
     */
    private fun createBitcoinOntologyStructure(): BitcoinOntologyStructure {
        val entities = createBitcoinEntityClasses()
        val relationships = createBitcoinRelationships(entities)
        val attributes = createBitcoinAttributes(entities)
        return BitcoinOntologyStructure(entities, relationships, attributes)
    }

    /**
     * Create all Bitcoin entity classes using the concept definitions
     */
    private fun createBitcoinEntityClasses(): BitcoinEntityClasses {
        // Create core entity classes from our class definitions
        val blockchain = createEntityClass(BitcoinClasses.BLOCKCHAIN)
        val block = createEntityClass(BitcoinClasses.BLOCK)
        val transaction = createEntityClass(BitcoinClasses.TRANSACTION)
        val address = createEntityClass(BitcoinClasses.ADDRESS)
        val utxo = createEntityClass(BitcoinClasses.UTXO)
        val mining =
            model.createClass("${BitcoinNamespace.URI}Mining") {
                label("Bitcoin Mining")
                comment("The process of creating new blocks by solving proof-of-work puzzles")
            }
        val node = createEntityClass(BitcoinClasses.NODE)
        val wallet = createEntityClass(BitcoinClasses.WALLET)
        val script = createEntityClass(BitcoinClasses.SCRIPT)
        val transactionInput = createEntityClass(BitcoinClasses.TRANSACTION_INPUT)
        val transactionOutput = createEntityClass(BitcoinClasses.TRANSACTION_OUTPUT)
        val outpoint = createEntityClass(BitcoinClasses.OUTPOINT)
        val scriptPubKey = createEntityClass(BitcoinClasses.SCRIPT_PUB_KEY)
        val consensusRule = createEntityClass(BitcoinClasses.CONSENSUS_RULE)
        val cryptography = createEntityClass(BitcoinClasses.CRYPTOGRAPHIC_PRIMITIVE)
        val network = createEntityClass(BitcoinClasses.NETWORK)

        // Create important subclasses for better organization
        createBitcoinSubclasses(node, script, transaction, cryptography, scriptPubKey)

        return BitcoinEntityClasses(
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
    }

    /**
     * Helper function to create an entity class from a class definition
     */
    private fun createEntityClass(classDefinition: ClassDefinition) =
        model.createClass("${BitcoinNamespace.URI}${classDefinition.name}") {
            label(classDefinition.label)
            comment(
                "${classDefinition.description}${if (classDefinition.examples.isNotEmpty()) {
                    ". Examples: ${classDefinition.examples.joinToString(
                        ", ",
                    )}"
                } else {
                    ""
                }}",
            )
        }

    /**
     * Create important Bitcoin subclasses to show inheritance relationships
     */
    private fun createBitcoinSubclasses(
        nodeClass: OntClass,
        scriptClass: OntClass,
        transactionClass: OntClass,
        cryptographyClass: OntClass,
        scriptPubKeyClass: OntClass,
    ) {
        // Node types
        model.createClass("${BitcoinNamespace.URI}FullNode") {
            label("Full Node")
            comment("A Bitcoin node that downloads and validates the entire blockchain")
            superClass(nodeClass)
        }

        model.createClass("${BitcoinNamespace.URI}LightNode") {
            label("Light Node (SPV)")
            comment("A lightweight Bitcoin client that only downloads block headers")
            superClass(nodeClass)
        }

        // Script types
        model.createClass("${BitcoinNamespace.URI}P2PKH") {
            label("Pay to Public Key Hash")
            comment("Standard Bitcoin script that pays to a public key hash (Bitcoin address)")
            superClass(scriptClass)
        }

        model.createClass("${BitcoinNamespace.URI}P2SH") {
            label("Pay to Script Hash")
            comment("Script that pays to a hash of a script, enabling complex conditions")
            superClass(scriptClass)
        }

        // ScriptPubKey as a specialization of Script
        scriptPubKeyClass.addSuperClass(scriptClass)

        // Transaction types
        model.createClass("${BitcoinNamespace.URI}SegWitTransaction") {
            label("Segregated Witness Transaction")
            comment("Transaction format that separates signature data to increase block capacity")
            superClass(transactionClass)
        }

        // Cryptographic primitives
        model.createClass("${BitcoinNamespace.URI}SHA256") {
            label("SHA-256 Hash Function")
            comment("Cryptographic hash function used throughout Bitcoin")
            superClass(cryptographyClass)
        }

        model.createClass("${BitcoinNamespace.URI}ECDSA") {
            label("Elliptic Curve Digital Signature Algorithm")
            comment("Digital signature algorithm used to sign Bitcoin transactions")
            superClass(cryptographyClass)
        }
    }

    /**
     * Create Bitcoin relationship properties (how entities relate to each other)
     */
    private fun createBitcoinRelationships(entities: BitcoinEntityClasses): BitcoinRelationshipProperties {
        // Create relationship properties from our relationship definitions
        // Generic relationships without strict domain/range to allow reuse
        val contains =
            model.createObjectProperty("${BitcoinNamespace.URI}${BitcoinObjectProperties.CONTAINS.name}") {
                label(BitcoinObjectProperties.CONTAINS.label)
                comment(BitcoinObjectProperties.CONTAINS.description)
            }
        val follows = createRelationshipProperty(BitcoinObjectProperties.FOLLOWS, entities.block, entities.block)
        val validates = createRelationshipProperty(BitcoinObjectProperties.VALIDATES, entities.node, entities.transaction)
        val mines = createRelationshipProperty(BitcoinObjectProperties.MINES, entities.node, entities.block)
        val broadcasts = createRelationshipProperty(BitcoinObjectProperties.BROADCASTS, entities.node, entities.transaction)
        val signs = createRelationshipProperty(BitcoinObjectProperties.SIGNS, entities.wallet, entities.transaction)

        val verifies =
            model.createObjectProperty("${BitcoinNamespace.URI}verifies") {
                label("verifies")
                comment("Generic verification relationship between entities")
            }

        val has =
            model.createObjectProperty("${BitcoinNamespace.URI}${BitcoinObjectProperties.HAS.name}") {
                label(BitcoinObjectProperties.HAS.label)
                comment(BitcoinObjectProperties.HAS.description)
            }

        val belongsTo =
            model.createObjectProperty("${BitcoinNamespace.URI}belongsTo") {
                label("belongs to")
                comment("Generic ownership or membership relationship")
            }

        val implements =
            model.createObjectProperty("${BitcoinNamespace.URI}implements") {
                label("implements")
                comment("Implementation relationship between abstract and concrete entities")
            }

        // "secures" applies to multiple entity types (e.g., blocks, transactions).
        // Use OWL.Thing as a generic range to avoid incorrect range violations.
        val secures =
            model.createObjectProperty("${BitcoinNamespace.URI}${BitcoinObjectProperties.SECURES.name}") {
                label(BitcoinObjectProperties.SECURES.label)
                comment(BitcoinObjectProperties.SECURES.description)
                domain(entities.cryptography)
                // Ensure OWL.Thing exists as range using URI helper
                range(OWL.Thing.uri)
            }

        // Create the new critical relationships
        val sendsTo = createRelationshipProperty(BitcoinObjectProperties.SENDS_TO, entities.transaction, entities.address)
        val controls = createRelationshipProperty(BitcoinObjectProperties.CONTROLS, entities.wallet, entities.address)
        val connectsTo = createRelationshipProperty(BitcoinObjectProperties.CONNECTS_TO, entities.node, entities.network)
        val createsUTXO = createRelationshipProperty(BitcoinObjectProperties.CREATES_UTXO, entities.transactionOutput, entities.utxo)
        val spendsFrom = createRelationshipProperty(BitcoinObjectProperties.SPENDS_FROM, entities.transactionInput, entities.address)
        val appliesTo = createRelationshipProperty(BitcoinObjectProperties.APPLIES_TO, entities.consensusRule, entities.network)
        val references = createRelationshipProperty(BitcoinObjectProperties.REFERENCES, entities.outpoint, entities.transactionOutput)

        return BitcoinRelationshipProperties(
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
    }

    /**
     * Helper function to create a relationship property from a definition
     */
    private fun createRelationshipProperty(
        relationship: ObjectPropertyDefinition,
        domainClass: OntClass,
        rangeClass: OntClass,
    ) = model.createObjectProperty("${BitcoinNamespace.URI}${relationship.name}") {
        label(relationship.label)
        comment("${relationship.description}${if (relationship.examples.isNotEmpty()) ". Example: ${relationship.examples[0]}" else ""}")
        domain(domainClass)
        range(rangeClass)
    }

    /**
     * Create Bitcoin attribute properties (characteristics that entities can have)
     */
    private fun createBitcoinAttributes(entities: BitcoinEntityClasses): BitcoinAttributeProperties {
        // Create attribute properties from our property definitions
        val hash = createAttributeProperty(BitcoinDatatypeProperties.HASH, entities.block) { stringRange() }
        // Also applicable to Transactions
        hash.addDomain(entities.transaction)

        val merkleRoot = createAttributeProperty(BitcoinDatatypeProperties.MERKLE_ROOT, entities.block) { stringRange() }
        val previousBlockHash = createAttributeProperty(BitcoinDatatypeProperties.PREVIOUS_BLOCK_HASH, entities.block) { stringRange() }
        val height = createAttributeProperty(BitcoinDatatypeProperties.HEIGHT, entities.block) { integerRange() }

        val timestamp =
            model.createDatatypeProperty("${BitcoinNamespace.URI}${BitcoinDatatypeProperties.TIMESTAMP.name}") {
                label(BitcoinDatatypeProperties.TIMESTAMP.label)
                comment("${BitcoinDatatypeProperties.TIMESTAMP.description}. Example: ${BitcoinDatatypeProperties.TIMESTAMP.examples[0]}")
                // Applies to both blocks and transactions
                domain(entities.block)
                domain(entities.transaction)
                dateTimeRange()
            }

        val difficulty = createAttributeProperty(BitcoinDatatypeProperties.DIFFICULTY, entities.block) { doubleRange() }
        val value = createAttributeProperty(BitcoinDatatypeProperties.VALUE, entities.utxo) { decimalRange() }
        // Also applicable to Transactions and TransactionOutputs for values
        value.addDomain(entities.transaction)
        value.addDomain(entities.transactionOutput)
        val nonce = createAttributeProperty(BitcoinDatatypeProperties.NONCE, entities.block) { integerRange() }

        val version =
            model.createDatatypeProperty("${BitcoinNamespace.URI}${BitcoinDatatypeProperties.VERSION.name}") {
                label(BitcoinDatatypeProperties.VERSION.label)
                comment(
                    "${BitcoinDatatypeProperties.VERSION.description}. Examples: ${BitcoinDatatypeProperties.VERSION.examples.joinToString(
                        ", ",
                    )}",
                )
                // Applies to both blocks and transactions
                domain(entities.block)
                domain(entities.transaction)
                integerRange()
            }

        // Block-specific properties
        val transactionCount = createAttributeProperty(BitcoinDatatypeProperties.TRANSACTION_COUNT, entities.block) { integerRange() }
        val blockSize = createAttributeProperty(BitcoinDatatypeProperties.BLOCK_SIZE, entities.block) { integerRange() }

        // Transaction-specific properties
        val lockTime = createAttributeProperty(BitcoinDatatypeProperties.LOCK_TIME, entities.transaction) { integerRange() }
        val inputCount = createAttributeProperty(BitcoinDatatypeProperties.INPUT_COUNT, entities.transaction) { integerRange() }
        val outputCount = createAttributeProperty(BitcoinDatatypeProperties.OUTPUT_COUNT, entities.transaction) { integerRange() }
        val fee = createAttributeProperty(BitcoinDatatypeProperties.FEE, entities.transaction) { integerRange() }

        // UTXO-specific properties
        val confirmations = createAttributeProperty(BitcoinDatatypeProperties.CONFIRMATIONS, entities.utxo) { integerRange() }
        val spendable = createAttributeProperty(BitcoinDatatypeProperties.SPENDABLE, entities.utxo) { booleanRange() }

        // Address-specific properties
        val addressType = createAttributeProperty(BitcoinDatatypeProperties.ADDRESS_TYPE, entities.address) { stringRange() }
        val publicKey = createAttributeProperty(BitcoinDatatypeProperties.PUBLIC_KEY_HEX, entities.address) { stringRange() }

        return BitcoinAttributeProperties(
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
    }

    /**
     * Helper function to create an attribute property from a definition
     */
    private fun createAttributeProperty(
        property: DatatypePropertyDefinition,
        domainClass: OntClass,
        rangeSetup: DatatypePropertyBuilder.() -> Unit,
    ) = model.createDatatypeProperty("${BitcoinNamespace.URI}${property.name}") {
        label(property.label)
        comment("${property.description}${if (property.examples.isNotEmpty()) ". Example: ${property.examples[0]}" else ""}")
        domain(domainClass)
        rangeSetup()
    }

    /**
     * Define ontology constraints and restrictions that ensure data quality
     */
    private fun defineOntologyConstraints() {
        // Define logical constraints using the DSL
        model.restrictions {
            // Every block must contain at least one transaction (coinbase)
            structure.entities.block.addRestriction(
                someValuesFrom(structure.relationships.contains, structure.entities.transaction),
            )

            // Blockchain must contain blocks
            structure.entities.blockchain.addRestriction(
                someValuesFrom(structure.relationships.contains, structure.entities.block),
            )

            // Transactions must contain at least one output (inputs may be zero for coinbase)
            structure.entities.transaction.addRestriction(
                someValuesFrom(structure.relationships.contains, structure.entities.transactionOutput),
            )

            // Output must have a ScriptPubKey
            structure.entities.transactionOutput.addRestriction(
                someValuesFrom(structure.relationships.has, structure.entities.scriptPubKey),
            )

            // Input should point to a previous outpoint
            structure.entities.transactionInput.addRestriction(
                someValuesFrom(structure.relationships.has, structure.entities.outpoint),
            )

            // Every block must have exactly one hash
            structure.entities.block.addRestriction(
                exactCardinality(structure.attributes.hash, 1),
            )

            // Every block must have exactly one height
            structure.entities.block.addRestriction(
                exactCardinality(structure.attributes.height, 1),
            )

            // Every transaction must have exactly one hash
            structure.entities.transaction.addRestriction(
                exactCardinality(structure.attributes.hash, 1),
            )

            // Every UTXO must have exactly one value
            structure.entities.utxo.addRestriction(
                exactCardinality(structure.attributes.value, 1),
            )

            // Every address should have exactly one address type
            structure.entities.address.addRestriction(
                exactCardinality(structure.attributes.addressType, 1),
            )

            // Transaction outputs create UTXOs
            structure.entities.transactionOutput.addRestriction(
                someValuesFrom(structure.relationships.createsUTXO, structure.entities.utxo),
            )

            // Wallets control addresses
            structure.entities.wallet.addRestriction(
                someValuesFrom(structure.relationships.controls, structure.entities.address),
            )

            // Nodes connect to networks
            structure.entities.node.addRestriction(
                someValuesFrom(structure.relationships.connectsTo, structure.entities.network),
            )
        }

        // Make critical properties functional (each entity has exactly one value)
        defineFunctionalProperties()

        // Define inverse properties for better querying
        createInverseProperties()

        // Create address type hierarchy for better classification
        createAddressTypeHierarchy()
    }

    /**
     * Make critical properties functional for data integrity
     */
    private fun defineFunctionalProperties() {
        // Hash properties should be functional - each entity has exactly one hash
        structure.attributes.hash.convertToFunctionalProperty()
        structure.attributes.merkleRoot.convertToFunctionalProperty()
        structure.attributes.previousBlockHash.convertToFunctionalProperty()

        // Height should be functional - each block has exactly one height
        structure.attributes.height.convertToFunctionalProperty()

        // Value should be functional - each UTXO has exactly one value
        structure.attributes.value.convertToFunctionalProperty()

        // Address type should be functional
        structure.attributes.addressType.convertToFunctionalProperty()

        // Block size and transaction counts should be functional
        structure.attributes.blockSize.convertToFunctionalProperty()
        structure.attributes.transactionCount.convertToFunctionalProperty()
        structure.attributes.inputCount.convertToFunctionalProperty()
        structure.attributes.outputCount.convertToFunctionalProperty()
    }

    /**
     * Create address type hierarchy for better classification
     */
    private fun createAddressTypeHierarchy() {
        // Create address type subclasses
        val p2pkhAddress =
            model.createClass("${BitcoinNamespace.URI}P2PKHAddress") {
                label("Pay to Public Key Hash Address")
                comment("Legacy Bitcoin address format starting with '1'")
                superClass(structure.entities.address)
            }

        val p2shAddress =
            model.createClass("${BitcoinNamespace.URI}P2SHAddress") {
                label("Pay to Script Hash Address")
                comment("Script address format starting with '3'")
                superClass(structure.entities.address)
            }

        val p2wpkhAddress =
            model.createClass("${BitcoinNamespace.URI}P2WPKHAddress") {
                label("Pay to Witness Public Key Hash Address")
                comment("Native SegWit address format (bech32)")
                superClass(structure.entities.address)
            }

        val p2wshAddress =
            model.createClass("${BitcoinNamespace.URI}P2WSHAddress") {
                label("Pay to Witness Script Hash Address")
                comment("Native SegWit script address format (bech32)")
                superClass(structure.entities.address)
            }

        val p2trAddress =
            model.createClass("${BitcoinNamespace.URI}P2TRAddress") {
                label("Pay to Taproot Address")
                comment("Taproot address format (bech32m)")
                superClass(structure.entities.address)
            }
    }

    /**
     * Create inverse properties to enable bidirectional relationships
     */
    private fun createInverseProperties() {
        val isContainedIn =
            model.createObjectProperty("${BitcoinNamespace.URI}isContainedIn") {
                label("is contained in")
                comment("Inverse of 'contains' - shows what contains this entity")
            }
        structure.relationships.contains.addInverseOf(isContainedIn)

        val precedes =
            model.createObjectProperty("${BitcoinNamespace.URI}precedes") {
                label("precedes")
                comment("Inverse of 'follows' - shows what comes before this block")
            }
        structure.relationships.follows.addInverseOf(precedes)

        val isControlledBy =
            model.createObjectProperty("${BitcoinNamespace.URI}isControlledBy") {
                label("is controlled by")
                comment("Inverse of 'controls' - shows which wallet controls this address")
            }
        structure.relationships.controls.addInverseOf(isControlledBy)

        val receivesFrom =
            model.createObjectProperty("${BitcoinNamespace.URI}receivesFrom") {
                label("receives from")
                comment("Inverse of 'sendsTo' - shows which transactions send to this address")
            }
        structure.relationships.sendsTo.addInverseOf(receivesFrom)
    }

    /**
     * Establish relationships between Bitcoin individuals (real-world examples)
     */
    private fun establishIndividualRelationships() {
        // Get the famous individuals that were created
        val genesisBlock = individuals.blocks.find { it.uri.contains("GenesisBlock") }
        val firstCoinbase = individuals.transactions.find { it.uri.contains("FirstCoinbase") }
        val bitcoinBlockchain =
            model.createIndividual("${BitcoinNamespace.URI}Bitcoin", structure.entities.blockchain) {
                label("Bitcoin Blockchain")
                comment("The main Bitcoin blockchain containing all valid transactions since 2009")
            }

        // Establish key relationships between individuals
        genesisBlock?.let { genesis ->
            bitcoinBlockchain.addProperty(structure.relationships.contains, genesis)
            firstCoinbase?.let { coinbase ->
                genesis.addProperty(structure.relationships.contains, coinbase)
            }
        }

        // Connect block sequence relationships
        val block100k = individuals.blocks.find { it.uri.contains("Block100000") }
        genesisBlock?.let { genesis ->
            block100k?.addProperty(structure.relationships.follows, genesis)
        }

        // Connect cryptographic primitives to what they secure
        val doubleSHA256 = individuals.cryptographicPrimitives.find { it.uri.contains("DoubleSHA256") }
        val secp256k1 = individuals.cryptographicPrimitives.find { it.uri.contains("Secp256k1") }
        val merkleTree = individuals.cryptographicPrimitives.find { it.uri.contains("MerkleTree") }

        doubleSHA256?.addProperty(structure.relationships.secures, structure.entities.block)
        secp256k1?.addProperty(structure.relationships.secures, structure.entities.transaction)
        merkleTree?.addProperty(structure.relationships.secures, structure.entities.block)
    }

    /**
     * Execute and print results of a SPARQL query with helpful formatting
     */
    fun printQueryResults(sparqlQuery: String) {
        println("\n=== Executing SPARQL Query ===")
        println(sparqlQuery)
        println("\n=== Query Results ===")

        query(sparqlQuery, model) { qexec ->
            val results = qexec.execSelect()
            var count = 0
            results.forEach { solution ->
                println("${++count}. $solution")
            }
            if (count == 0) {
                println("No results found.")
            } else {
                println("\nTotal results: $count")
            }
        }
    }

    /**
     * Execute a SPARQL CONSTRUCT query to create new RDF statements
     */
    fun executeConstructQuery(sparqlQuery: String): Model = model.executeConstruct(sparqlQuery)

    /**
     * Execute a SPARQL ASK query to check if a pattern exists
     */
    fun executeAskQuery(sparqlQuery: String): Boolean = model.executeAsk(sparqlQuery)

    /**
     * Save the Bitcoin ontology to a file in the specified RDF format
     */
    fun saveToFile(
        filename: String,
        format: String = "RDF/XML",
    ) {
        FileOutputStream(filename).use { out ->
            model.write(out, format)
        }
        println("✓ Bitcoin ontology saved to $filename in $format format")
        println("  File contains ${model.size()} RDF statements")
    }

    /**
     * Validate the Bitcoin ontology model and report any issues
     */
    fun printModelValidity(): Boolean {
        val validity = model.validate()
        println("\n=== Bitcoin Ontology Validation ===")
        if (validity.isValid) {
            println("✓ Model validation: PASSED")
            println("  The Bitcoin ontology is logically consistent and well-formed")
        } else {
            println("✗ Model validation: FAILED")
            println("  Issues found:")
            validity.reports.forEach { report ->
                println("    - ${report.description}")
            }
        }
        return validity.isValid
    }

    /**
     * Show statements that were automatically inferred by the reasoning engine
     */
    fun printInferredStatements() {
        println("\n=== Bitcoin Ontology Inferences ===")
        val baseModel = ModelFactory.createDefaultModel()
        baseModel.add(model.baseModel)

        val infModel = model.difference(baseModel)
        val inferenceCount = infModel.size()
        println("Number of inferred statements: $inferenceCount")

        if (inferenceCount > 0) {
            println("\nSample inferred relationships (first 5):")
            infModel.listStatements().take(5).forEach { stmt ->
                val subject = stmt.subject.localName ?: stmt.subject.toString()
                val predicate = stmt.predicate.localName ?: stmt.predicate.toString()
                val obj = stmt.`object`.toString()
                println("  $subject → $predicate → $obj")
            }
            if (inferenceCount > 5) {
                println("  ... and ${inferenceCount - 5} more inferences")
            }
        } else {
            println("  No additional statements were inferred from the ontology rules")
        }
    }

    /**
     * Print comprehensive statistics about the Bitcoin ontology
     */
    fun printStatistics() {
        println("\n=== Bitcoin Ontology Statistics ===")
        println("📊 Structure:")
        println("   • Classes (Entity Types): ${model.classCount()}")
        println("   • Object Properties (Relationships): ${model.objectPropertyCount()}")
        println("   • Datatype Properties (Attributes): ${model.datatypePropertyCount()}")
        println("   • Individuals (Real Examples): ${model.individualCount()}")
        println("   • Total RDF Statements: ${model.size()}")

        println("\n📈 Content Breakdown:")
        println(structure.getStatistics())
        println(individuals.getStatistics())

        // Validation summary
        val validation = structure.validate()
        if (validation.isValid) {
            println("\n✅ Ontology Structure: Valid and Complete")
        } else {
            println("\n⚠️  Ontology Structure: ${validation.message}")
        }
    }

    /**
     * Get access to the underlying Jena model for advanced operations
     */
    fun getModel(): OntModel = model

    /**
     * Get the Bitcoin ontology structure for programmatic access
     */
    fun getStructure(): BitcoinOntologyStructure = structure

    /**
     * Get the Bitcoin individuals for programmatic access
     */
    fun getIndividuals(): BitcoinIndividualSet = individuals
}
