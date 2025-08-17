package bitcoin

/**
 * Bitcoin OWL2 Properties Definition
 *
 * This file defines all OWL2 Properties in the Bitcoin ontology, properly separated
 * according to OWL2 specification:
 *
 * - ObjectProperties: Relations between individuals (btc:Block btc:contains btc:Transaction)
 * - DatatypeProperties: Relations between individuals and literal values (btc:Block btc:height "750000"^^xsd:integer)
 *
 * Following OWL2 specification for properties:
 * - Properties have domains (what can have this property)
 * - Properties have ranges (what values this property can have)
 * - ObjectProperties connect individuals to other individuals
 * - DatatypeProperties connect individuals to literal values
 */

/**
 * Data class representing an OWL2 ObjectProperty definition
 */
data class ObjectPropertyDefinition(
    val name: String,
    val label: String,
    val description: String,
    val domainClasses: List<String>,
    val rangeClasses: List<String>,
    val examples: List<String> = emptyList(),
    val characteristics: List<PropertyCharacteristic> = emptyList(),
)

/**
 * Data class representing an OWL2 DatatypeProperty definition
 */
data class DatatypePropertyDefinition(
    val name: String,
    val label: String,
    val description: String,
    val domainClasses: List<String>,
    val rangeDatatype: String, // XSD datatype like "xsd:string", "xsd:integer"
    val examples: List<String> = emptyList(),
    val isFunctional: Boolean = false, // Each individual has at most one value
)

/**
 * Property characteristics following OWL2 specification
 */
enum class PropertyCharacteristic {
    FUNCTIONAL, // Each individual has at most one value
    INVERSE_FUNCTIONAL, // Each value is related to at most one individual
    TRANSITIVE, // If A relates to B and B relates to C, then A relates to C
    SYMMETRIC, // If A relates to B, then B relates to A
    ASYMMETRIC, // If A relates to B, then B does not relate to A
    REFLEXIVE, // Every individual relates to itself
    IRREFLEXIVE, // No individual relates to itself
}

// ============================================================================
// BITCOIN OBJECT PROPERTIES (Individual to Individual Relations)
// ============================================================================

object BitcoinObjectProperties {
    // ============================================================================
    // STRUCTURAL CONTAINMENT RELATIONS
    // ============================================================================

    val CONTAINS =
        ObjectPropertyDefinition(
            name = "contains",
            label = "contains",
            description = "Generic containment relation indicating one entity contains another as a component",
            domainClasses = listOf("Blockchain", "Block", "Transaction", "Script"),
            rangeClasses = listOf("Block", "Transaction", "TransactionInput", "TransactionOutput"),
            examples =
                listOf(
                    "Bitcoin blockchain contains genesis block",
                    "Block #750000 contains coinbase transaction",
                    "Transaction contains two outputs",
                ),
            characteristics = listOf(PropertyCharacteristic.TRANSITIVE),
        )

    val HAS =
        ObjectPropertyDefinition(
            name = "has",
            label = "has",
            description = "Generic compositional relation indicating possession or association of parts/attributes",
            domainClasses = listOf("TransactionInput", "TransactionOutput", "Transaction", "Block"),
            rangeClasses = listOf("Outpoint", "ScriptPubKey", "ScriptSig", "Script"),
            examples =
                listOf(
                    "Transaction input has previous outpoint",
                    "Transaction output has ScriptPubKey",
                    "Block has merkle root",
                ),
        )

    val BELONGS_TO =
        ObjectPropertyDefinition(
            name = "belongsTo",
            label = "belongs to",
            description = "Inverse containment relation indicating membership or ownership",
            domainClasses = listOf("Transaction", "TransactionInput", "TransactionOutput", "UTXO"),
            rangeClasses = listOf("Block", "Transaction", "Address"),
            examples =
                listOf(
                    "Coinbase transaction belongs to genesis block",
                    "UTXO belongs to address",
                    "Transaction output belongs to transaction",
                ),
        )

    // ============================================================================
    // TEMPORAL AND SEQUENCE RELATIONS
    // ============================================================================

    val FOLLOWS =
        ObjectPropertyDefinition(
            name = "follows",
            label = "follows",
            description = "Establishes chronological order, indicating one block comes after another",
            domainClasses = listOf("Block"),
            rangeClasses = listOf("Block"),
            examples =
                listOf(
                    "Block #1 follows genesis block",
                    "Block #750001 follows block #750000",
                ),
            characteristics = listOf(PropertyCharacteristic.TRANSITIVE, PropertyCharacteristic.ASYMMETRIC),
        )

    val PRECEDES =
        ObjectPropertyDefinition(
            name = "precedes",
            label = "precedes",
            description = "Inverse of follows, indicating one block comes before another",
            domainClasses = listOf("Block"),
            rangeClasses = listOf("Block"),
            examples =
                listOf(
                    "Genesis block precedes all other blocks",
                    "Block #750000 precedes block #750001",
                ),
            characteristics = listOf(PropertyCharacteristic.TRANSITIVE, PropertyCharacteristic.ASYMMETRIC),
        )

    // ============================================================================
    // NETWORK AND NODE RELATIONS
    // ============================================================================

    val CONNECTS_TO =
        ObjectPropertyDefinition(
            name = "connectsTo",
            label = "connects to",
            description = "A node connects to and participates in a specific Bitcoin network",
            domainClasses = listOf("Node"),
            rangeClasses = listOf("Network"),
            examples =
                listOf(
                    "Bitcoin Core node connects to mainnet",
                    "Test node connects to testnet",
                ),
            characteristics = listOf(PropertyCharacteristic.FUNCTIONAL),
        )

    val VALIDATES =
        ObjectPropertyDefinition(
            name = "validates",
            label = "validates",
            description = "A node verifies the correctness and validity of transactions or blocks",
            domainClasses = listOf("Node"),
            rangeClasses = listOf("Transaction", "Block"),
            examples =
                listOf(
                    "Full node validates incoming transaction",
                    "Mining node validates block candidate",
                ),
        )

    val BROADCASTS =
        ObjectPropertyDefinition(
            name = "broadcasts",
            label = "broadcasts",
            description = "A node propagates transactions or blocks across the network to peers",
            domainClasses = listOf("Node"),
            rangeClasses = listOf("Transaction", "Block"),
            examples =
                listOf(
                    "Node broadcasts new transaction to peers",
                    "Mining node broadcasts newly mined block",
                ),
        )

    val MINES =
        ObjectPropertyDefinition(
            name = "mines",
            label = "mines",
            description = "A mining node creates a new block through proof-of-work computation",
            domainClasses = listOf("MiningNode", "MiningPool"),
            rangeClasses = listOf("Block"),
            examples =
                listOf(
                    "Antpool mines block #750000",
                    "Solo miner mines block with custom coinbase",
                ),
        )

    // ============================================================================
    // WALLET AND TRANSACTION RELATIONS
    // ============================================================================

    val SIGNS =
        ObjectPropertyDefinition(
            name = "signs",
            label = "signs",
            description = "A wallet cryptographically signs a transaction to authorize spending",
            domainClasses = listOf("Wallet"),
            rangeClasses = listOf("Transaction"),
            examples =
                listOf(
                    "Hardware wallet signs outgoing payment",
                    "Multisig wallet signs with multiple keys",
                ),
        )

    val CONTROLS =
        ObjectPropertyDefinition(
            name = "controls",
            label = "controls",
            description = "A wallet controls and manages Bitcoin addresses through private key ownership",
            domainClasses = listOf("Wallet"),
            rangeClasses = listOf("Address", "PrivateKey"),
            examples =
                listOf(
                    "Hardware wallet controls multiple P2WPKH addresses",
                    "Mobile wallet controls change addresses",
                ),
        )

    val SENDS_TO =
        ObjectPropertyDefinition(
            name = "sendsTo",
            label = "sends to",
            description = "A transaction sends Bitcoin value to a destination address",
            domainClasses = listOf("Transaction"),
            rangeClasses = listOf("Address"),
            examples =
                listOf(
                    "Payment transaction sends to recipient address",
                    "Transaction sends change to wallet address",
                ),
        )

    val SPENDS_FROM =
        ObjectPropertyDefinition(
            name = "spendsFrom",
            label = "spends from",
            description = "A transaction input spends Bitcoin from a source address",
            domainClasses = listOf("TransactionInput"),
            rangeClasses = listOf("Address", "UTXO"),
            examples =
                listOf(
                    "Input spends from previous transaction output",
                    "Input spends UTXO controlled by sender",
                ),
        )

    // ============================================================================
    // UTXO AND OUTPUT RELATIONS
    // ============================================================================

    val CREATES_UTXO =
        ObjectPropertyDefinition(
            name = "createsUTXO",
            label = "creates UTXO",
            description = "A transaction output creates a new unspent transaction output (UTXO)",
            domainClasses = listOf("TransactionOutput"),
            rangeClasses = listOf("UTXO"),
            examples =
                listOf(
                    "Payment output creates spendable UTXO",
                    "Change output creates UTXO for sender",
                ),
            characteristics = listOf(PropertyCharacteristic.FUNCTIONAL),
        )

    val REFERENCES =
        ObjectPropertyDefinition(
            name = "references",
            label = "references",
            description = "An outpoint references a specific previous transaction output by txid and index",
            domainClasses = listOf("Outpoint"),
            rangeClasses = listOf("TransactionOutput"),
            examples =
                listOf(
                    "Outpoint references genesis coinbase output",
                    "Input outpoint references previous payment output",
                ),
            characteristics = listOf(PropertyCharacteristic.FUNCTIONAL),
        )

    // ============================================================================
    // CRYPTOGRAPHIC RELATIONS
    // ============================================================================

    val SECURES =
        ObjectPropertyDefinition(
            name = "secures",
            label = "secures",
            description = "Cryptographic primitives provide security guarantees for Bitcoin entities",
            domainClasses = listOf("CryptographicPrimitive"),
            rangeClasses = listOf("Block", "Transaction", "Address", "Script"),
            examples =
                listOf(
                    "SHA-256 secures block headers through proof-of-work",
                    "ECDSA secures transaction signatures",
                    "Merkle trees secure transaction inclusion proofs",
                ),
        )

    val USES_KEY =
        ObjectPropertyDefinition(
            name = "usesKey",
            label = "uses key",
            description = "An address or script uses a specific public key for verification",
            domainClasses = listOf("Address", "Script"),
            rangeClasses = listOf("PublicKey"),
            examples =
                listOf(
                    "P2PKH address uses public key for spending",
                    "Multisig script uses multiple public keys",
                ),
        )

    val DERIVES_FROM =
        ObjectPropertyDefinition(
            name = "derivesFrom",
            label = "derives from",
            description = "One cryptographic entity is mathematically derived from another",
            domainClasses = listOf("PublicKey", "Address"),
            rangeClasses = listOf("PrivateKey", "PublicKey"),
            examples =
                listOf(
                    "Public key derives from private key",
                    "Bitcoin address derives from public key hash",
                ),
            characteristics = listOf(PropertyCharacteristic.FUNCTIONAL),
        )

    // ============================================================================
    // CONSENSUS AND PROTOCOL RELATIONS
    // ============================================================================

    val APPLIES_TO =
        ObjectPropertyDefinition(
            name = "appliesTo",
            label = "applies to",
            description = "A consensus rule or protocol feature applies to specific network or entity types",
            domainClasses = listOf("ConsensusRule", "ProtocolVersion"),
            rangeClasses = listOf("Network", "Transaction", "Block"),
            examples =
                listOf(
                    "Block size limit applies to mainnet",
                    "SegWit rules apply to witness transactions",
                    "Taproot activation applies to specific block height",
                ),
        )

    val ENFORCES =
        ObjectPropertyDefinition(
            name = "enforces",
            label = "enforces",
            description = "A network or node enforces specific consensus rules",
            domainClasses = listOf("Network", "Node"),
            rangeClasses = listOf("ConsensusRule"),
            examples =
                listOf(
                    "Mainnet enforces 21M coin limit",
                    "Full nodes enforce script validation rules",
                ),
        )

    // ============================================================================
    // ALL OBJECT PROPERTIES REGISTRY
    // ============================================================================

    val ALL_OBJECT_PROPERTIES =
        listOf(
            // Structural relations
            CONTAINS,
            HAS,
            BELONGS_TO,
            // Temporal relations
            FOLLOWS,
            PRECEDES,
            // Network relations
            CONNECTS_TO,
            VALIDATES,
            BROADCASTS,
            MINES,
            // Wallet and transaction relations
            SIGNS,
            CONTROLS,
            SENDS_TO,
            SPENDS_FROM,
            // UTXO relations
            CREATES_UTXO,
            REFERENCES,
            // Cryptographic relations
            SECURES,
            USES_KEY,
            DERIVES_FROM,
            // Consensus relations
            APPLIES_TO,
            ENFORCES,
        )
}

// ============================================================================
// BITCOIN DATATYPE PROPERTIES (Individual to Literal Relations)
// ============================================================================

object BitcoinDatatypeProperties {
    // ============================================================================
    // CRYPTOGRAPHIC HASH PROPERTIES
    // ============================================================================

    val HASH =
        DatatypePropertyDefinition(
            name = "hash",
            label = "hash",
            description = "A cryptographic hash value that uniquely identifies the entity",
            domainClasses = listOf("Block", "Transaction"),
            rangeDatatype = "xsd:string",
            examples =
                listOf(
                    "000000000019d6689c085ae165831e934ff763ae46a2a6c172b3f1b60a8ce26f",
                    "4a5e1e4baab89f3a32518a88c31bc87f618f76673e2cc77ab2127b7afdeda33b",
                ),
            isFunctional = true,
        )

    val MERKLE_ROOT =
        DatatypePropertyDefinition(
            name = "merkleRoot",
            label = "merkle root",
            description = "The root hash of the Merkle tree containing all transactions in the block",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:string",
            examples = listOf("4a5e1e4baab89f3a32518a88c31bc87f618f76673e2cc77ab2127b7afdeda33b"),
            isFunctional = true,
        )

    val PREVIOUS_BLOCK_HASH =
        DatatypePropertyDefinition(
            name = "previousBlockHash",
            label = "previous block hash",
            description = "Hash of the previous block in the blockchain, creating the chain structure",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:string",
            examples = listOf("0000000000000000000000000000000000000000000000000000000000000000"),
            isFunctional = true,
        )

    // ============================================================================
    // NUMERIC IDENTIFIER PROPERTIES
    // ============================================================================

    val HEIGHT =
        DatatypePropertyDefinition(
            name = "height",
            label = "height",
            description = "The position of a block in the blockchain sequence (genesis block = 0)",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:nonNegativeInteger",
            examples = listOf("0", "100000", "750000"),
            isFunctional = true,
        )

    val VERSION =
        DatatypePropertyDefinition(
            name = "version",
            label = "version",
            description = "The protocol version number used by the block or transaction",
            domainClasses = listOf("Block", "Transaction"),
            rangeDatatype = "xsd:integer",
            examples = listOf("1", "2", "536870912"),
            isFunctional = true,
        )

    val NONCE =
        DatatypePropertyDefinition(
            name = "nonce",
            label = "nonce",
            description = "The proof-of-work solution value that makes the block hash meet difficulty target",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:nonNegativeInteger",
            examples = listOf("2083236893", "274148111"),
            isFunctional = true,
        )

    // ============================================================================
    // TEMPORAL PROPERTIES
    // ============================================================================

    val TIMESTAMP =
        DatatypePropertyDefinition(
            name = "timestamp",
            label = "timestamp",
            description = "The Unix timestamp indicating when the entity was created",
            domainClasses = listOf("Block", "Transaction"),
            rangeDatatype = "xsd:dateTime",
            examples = listOf("2009-01-03T18:15:05Z", "2023-12-01T10:30:00Z"),
            isFunctional = true,
        )

    val LOCK_TIME =
        DatatypePropertyDefinition(
            name = "lockTime",
            label = "lock time",
            description = "Earliest time or block height when transaction can be included in blockchain",
            domainClasses = listOf("Transaction"),
            rangeDatatype = "xsd:nonNegativeInteger",
            examples = listOf("0", "500000", "1640995200"),
            isFunctional = true,
        )

    // ============================================================================
    // VALUE AND AMOUNT PROPERTIES
    // ============================================================================

    val VALUE =
        DatatypePropertyDefinition(
            name = "value",
            label = "value",
            description = "The amount of Bitcoin in satoshis (1 BTC = 100,000,000 satoshis)",
            domainClasses = listOf("UTXO", "TransactionOutput", "Transaction"),
            rangeDatatype = "xsd:nonNegativeInteger",
            examples = listOf("5000000000", "100000000", "21000000"),
            isFunctional = true,
        )

    val FEE =
        DatatypePropertyDefinition(
            name = "fee",
            label = "transaction fee",
            description = "Fee paid for transaction processing and inclusion in a block, in satoshis",
            domainClasses = listOf("Transaction"),
            rangeDatatype = "xsd:nonNegativeInteger",
            examples = listOf("1000", "5000", "50000"),
            isFunctional = true,
        )

    // ============================================================================
    // SIZE AND COUNT PROPERTIES
    // ============================================================================

    val BLOCK_SIZE =
        DatatypePropertyDefinition(
            name = "blockSize",
            label = "block size",
            description = "The size of the block in bytes",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:positiveInteger",
            examples = listOf("285", "1000000", "1300000"),
            isFunctional = true,
        )

    val TRANSACTION_COUNT =
        DatatypePropertyDefinition(
            name = "transactionCount",
            label = "transaction count",
            description = "Number of transactions included in the block",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:positiveInteger",
            examples = listOf("1", "2500", "3200"),
            isFunctional = true,
        )

    val INPUT_COUNT =
        DatatypePropertyDefinition(
            name = "inputCount",
            label = "input count",
            description = "Number of inputs in the transaction",
            domainClasses = listOf("Transaction"),
            rangeDatatype = "xsd:positiveInteger",
            examples = listOf("1", "2", "100"),
            isFunctional = true,
        )

    val OUTPUT_COUNT =
        DatatypePropertyDefinition(
            name = "outputCount",
            label = "output count",
            description = "Number of outputs in the transaction",
            domainClasses = listOf("Transaction"),
            rangeDatatype = "xsd:positiveInteger",
            examples = listOf("1", "2", "50"),
            isFunctional = true,
        )

    val CONFIRMATIONS =
        DatatypePropertyDefinition(
            name = "confirmations",
            label = "confirmations",
            description = "Number of blocks that have been mined on top of the block containing this UTXO",
            domainClasses = listOf("UTXO"),
            rangeDatatype = "xsd:nonNegativeInteger",
            examples = listOf("0", "6", "100"),
            isFunctional = true,
        )

    // ============================================================================
    // MINING AND DIFFICULTY PROPERTIES
    // ============================================================================

    val DIFFICULTY =
        DatatypePropertyDefinition(
            name = "difficulty",
            label = "difficulty",
            description = "Mining difficulty target when the block was mined",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:double",
            examples = listOf("1.0", "16847561611896.0", "57119871304635.0"),
            isFunctional = true,
        )

    val BITS =
        DatatypePropertyDefinition(
            name = "bits",
            label = "bits",
            description = "Compact representation of the proof-of-work difficulty target",
            domainClasses = listOf("Block"),
            rangeDatatype = "xsd:hexBinary",
            examples = listOf("1d00ffff", "170236b1"),
            isFunctional = true,
        )

    // ============================================================================
    // ADDRESS AND KEY PROPERTIES
    // ============================================================================

    val ADDRESS_TYPE =
        DatatypePropertyDefinition(
            name = "addressType",
            label = "address type",
            description = "The format/encoding type of the Bitcoin address",
            domainClasses = listOf("Address"),
            rangeDatatype = "xsd:string",
            examples = listOf("P2PKH", "P2SH", "P2WPKH", "P2WSH", "P2TR"),
            isFunctional = true,
        )

    val PUBLIC_KEY_HEX =
        DatatypePropertyDefinition(
            name = "publicKeyHex",
            label = "public key hex",
            description = "The hexadecimal representation of the public key",
            domainClasses = listOf("PublicKey"),
            rangeDatatype = "xsd:hexBinary",
            examples =
                listOf(
                    "04678afdb0fe5548271967f1a67130b7105cd6a828e03909a67962e0ea1f61deb649f6bc3f4cef38c4f35504e51ec112de5c384df7ba0b8d578a4c702b6bf11d5f",
                ),
            isFunctional = true,
        )

    val ADDRESS_STRING =
        DatatypePropertyDefinition(
            name = "addressString",
            label = "address string",
            description = "The string representation of the Bitcoin address",
            domainClasses = listOf("Address"),
            rangeDatatype = "xsd:string",
            examples =
                listOf(
                    "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa",
                    "bc1qw508d6qejxtdg4y5r3zarvary0c5xw7kv8f3t4",
                ),
            isFunctional = true,
        )

    // ============================================================================
    // BOOLEAN STATE PROPERTIES
    // ============================================================================

    val SPENDABLE =
        DatatypePropertyDefinition(
            name = "spendable",
            label = "spendable",
            description = "Whether this UTXO can currently be spent (not locked by time/height)",
            domainClasses = listOf("UTXO"),
            rangeDatatype = "xsd:boolean",
            examples = listOf("true", "false"),
            isFunctional = true,
        )

    val IS_COINBASE =
        DatatypePropertyDefinition(
            name = "isCoinbase",
            label = "is coinbase",
            description = "Whether this transaction is a coinbase transaction (first in block)",
            domainClasses = listOf("Transaction"),
            rangeDatatype = "xsd:boolean",
            examples = listOf("true", "false"),
            isFunctional = true,
        )

    val IS_SEGWIT =
        DatatypePropertyDefinition(
            name = "isSegWit",
            label = "is SegWit",
            description = "Whether this transaction uses Segregated Witness format",
            domainClasses = listOf("Transaction"),
            rangeDatatype = "xsd:boolean",
            examples = listOf("true", "false"),
            isFunctional = true,
        )

    // ============================================================================
    // SCRIPT AND SIGNATURE PROPERTIES
    // ============================================================================

    val SCRIPT_HEX =
        DatatypePropertyDefinition(
            name = "scriptHex",
            label = "script hex",
            description = "The hexadecimal representation of the Bitcoin script",
            domainClasses = listOf("Script", "ScriptPubKey", "ScriptSig"),
            rangeDatatype = "xsd:hexBinary",
            examples = listOf("76a914389ffce9cd9ae88dcc0631e88a821ffdbe9bfe2615488ac"),
            isFunctional = true,
        )

    val SCRIPT_TYPE =
        DatatypePropertyDefinition(
            name = "scriptType",
            label = "script type",
            description = "The standardized type of Bitcoin script (P2PKH, P2SH, etc.)",
            domainClasses = listOf("Script", "ScriptPubKey"),
            rangeDatatype = "xsd:string",
            examples = listOf("P2PKH", "P2SH", "P2WPKH", "P2WSH", "P2TR", "NULLDATA"),
            isFunctional = true,
        )

    // ============================================================================
    // ALL DATATYPE PROPERTIES REGISTRY
    // ============================================================================

    val ALL_DATATYPE_PROPERTIES =
        listOf(
            // Cryptographic hashes
            HASH,
            MERKLE_ROOT,
            PREVIOUS_BLOCK_HASH,
            // Numeric identifiers
            HEIGHT,
            VERSION,
            NONCE,
            // Temporal properties
            TIMESTAMP,
            LOCK_TIME,
            // Values and amounts
            VALUE,
            FEE,
            // Size and count properties
            BLOCK_SIZE,
            TRANSACTION_COUNT,
            INPUT_COUNT,
            OUTPUT_COUNT,
            CONFIRMATIONS,
            // Mining properties
            DIFFICULTY,
            BITS,
            // Address and key properties
            ADDRESS_TYPE,
            PUBLIC_KEY_HEX,
            ADDRESS_STRING,
            // Boolean states
            SPENDABLE,
            IS_COINBASE,
            IS_SEGWIT,
            // Script properties
            SCRIPT_HEX,
            SCRIPT_TYPE,
        )

    /**
     * Get datatype properties organized by category
     */
    fun getPropertiesByCategory(): Map<String, List<DatatypePropertyDefinition>> =
        mapOf(
            "Cryptographic Hashes" to listOf(HASH, MERKLE_ROOT, PREVIOUS_BLOCK_HASH),
            "Numeric Identifiers" to listOf(HEIGHT, VERSION, NONCE),
            "Temporal Properties" to listOf(TIMESTAMP, LOCK_TIME),
            "Values and Amounts" to listOf(VALUE, FEE),
            "Size and Count" to listOf(BLOCK_SIZE, TRANSACTION_COUNT, INPUT_COUNT, OUTPUT_COUNT, CONFIRMATIONS),
            "Mining Properties" to listOf(DIFFICULTY, BITS),
            "Address and Key Properties" to listOf(ADDRESS_TYPE, PUBLIC_KEY_HEX, ADDRESS_STRING),
            "Boolean States" to listOf(SPENDABLE, IS_COINBASE, IS_SEGWIT),
            "Script Properties" to listOf(SCRIPT_HEX, SCRIPT_TYPE),
        )

    /**
     * Validate that all domain classes exist in BitcoinClasses
     */
    fun validateDomainClasses(availableClasses: List<String>): ValidationResult {
        val errors = mutableListOf<String>()

        ALL_DATATYPE_PROPERTIES.forEach { property ->
            property.domainClasses.forEach { domainClass ->
                if (!availableClasses.contains(domainClass)) {
                    errors.add("DatatypeProperty '${property.name}' references non-existent class '$domainClass'")
                }
            }
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            message = if (errors.isEmpty()) "All datatype property domains are valid" else "Domain validation errors found",
            errors = errors,
        )
    }
}
