package bitcoin

/**
 * Bitcoin OWL2 Classes Definition
 *
 * This file defines all OWL2 Classes (abstract types) in the Bitcoin ontology.
 * Classes represent categories or types of things in the Bitcoin ecosystem.
 *
 * Following OWL2 specification:
 * - Classes are abstract types that can have instances (Individuals)
 * - Classes can have subclass relationships (hierarchies)
 * - Classes can have properties that apply to their instances
 */

/**
 * Data class representing an OWL2 Class definition
 */
data class ClassDefinition(
    val name: String,
    val label: String,
    val description: String,
    val examples: List<String> = emptyList(),
    val superClasses: List<ClassDefinition> = emptyList(),
)

/**
 * Core Bitcoin Classes organized by functional categories
 */
object BitcoinClasses {
    // ============================================================================
    // CORE BLOCKCHAIN STRUCTURE CLASSES
    // ============================================================================

    val BLOCKCHAIN =
        ClassDefinition(
            name = "Blockchain",
            label = "Bitcoin Blockchain",
            description = "A distributed, immutable ledger containing all Bitcoin transactions since the genesis block",
            examples = listOf("Bitcoin mainnet", "Bitcoin testnet", "Bitcoin regtest"),
        )

    val BLOCK =
        ClassDefinition(
            name = "Block",
            label = "Block",
            description = "A collection of verified transactions bundled together with a proof-of-work solution",
            examples = listOf("Genesis block", "Block #100000", "Latest block"),
        )

    val TRANSACTION =
        ClassDefinition(
            name = "Transaction",
            label = "Bitcoin Transaction",
            description = "A digitally signed transfer of Bitcoin value from inputs to outputs",
            examples = listOf("Coinbase transaction", "Regular transfer", "Multi-signature transaction"),
        )

    // ============================================================================
    // TRANSACTION COMPONENT CLASSES
    // ============================================================================

    val TRANSACTION_INPUT =
        ClassDefinition(
            name = "TransactionInput",
            label = "Transaction Input",
            description = "A reference to a previous transaction output being spent",
            examples = listOf("Coinbase input", "Standard input with scriptSig"),
        )

    val TRANSACTION_OUTPUT =
        ClassDefinition(
            name = "TransactionOutput",
            label = "Transaction Output",
            description = "A new output created by a transaction that may later be spent",
            examples = listOf("Payment output", "Change output", "OP_RETURN output"),
        )

    val OUTPOINT =
        ClassDefinition(
            name = "Outpoint",
            label = "Outpoint",
            description = "A pair (txid, index) identifying a specific previous transaction output",
            examples = listOf("Reference to genesis block coinbase", "Reference to specific UTXO"),
        )

    val UTXO =
        ClassDefinition(
            name = "UTXO",
            label = "Unspent Transaction Output",
            description = "An output from a previous transaction that can be spent as input in a new transaction",
            examples = listOf("Coinbase UTXO", "Change UTXO", "Payment UTXO"),
            superClasses = listOf(TRANSACTION_OUTPUT),
        )

    // ============================================================================
    // CRYPTOGRAPHIC AND SCRIPT CLASSES
    // ============================================================================

    val SCRIPT =
        ClassDefinition(
            name = "Script",
            label = "Bitcoin Script",
            description = "A simple programming language used to define spending conditions for Bitcoin",
            examples = listOf("ScriptSig", "ScriptPubKey", "Redeem script"),
        )

    val SCRIPT_PUB_KEY =
        ClassDefinition(
            name = "ScriptPubKey",
            label = "ScriptPubKey",
            description = "The locking script that defines spending conditions for a transaction output",
            examples = listOf("P2PKH script", "P2SH script", "P2WPKH script"),
            superClasses = listOf(SCRIPT),
        )

    val SCRIPT_SIG =
        ClassDefinition(
            name = "ScriptSig",
            label = "ScriptSig",
            description = "The unlocking script that provides data to satisfy a ScriptPubKey",
            examples = listOf("P2PKH scriptSig", "P2SH scriptSig"),
            superClasses = listOf(SCRIPT),
        )

    val CRYPTOGRAPHIC_PRIMITIVE =
        ClassDefinition(
            name = "CryptographicPrimitive",
            label = "Cryptographic Primitive",
            description = "Mathematical functions and algorithms that secure Bitcoin transactions and blocks",
            examples = listOf("SHA-256 hashing", "ECDSA signatures", "Merkle trees"),
        )

    // ============================================================================
    // ADDRESS AND IDENTITY CLASSES
    // ============================================================================

    val ADDRESS =
        ClassDefinition(
            name = "Address",
            label = "Bitcoin Address",
            description = "A unique identifier where Bitcoin can be received",
            examples = listOf("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "bc1qw508d6qejxtdg4y5r3zarvary0c5xw7kv8f3t4"),
        )

    val PUBLIC_KEY =
        ClassDefinition(
            name = "PublicKey",
            label = "Public Key",
            description = "A cryptographic public key used to verify signatures and derive addresses",
            examples = listOf("Compressed public key", "Uncompressed public key"),
        )

    val PRIVATE_KEY =
        ClassDefinition(
            name = "PrivateKey",
            label = "Private Key",
            description = "A secret cryptographic key used to sign transactions and control Bitcoin",
            examples = listOf("WIF private key", "Raw private key"),
        )

    // ============================================================================
    // NETWORK AND INFRASTRUCTURE CLASSES
    // ============================================================================

    val NETWORK =
        ClassDefinition(
            name = "Network",
            label = "Bitcoin Network",
            description = "The peer-to-peer network that connects Bitcoin nodes worldwide",
            examples = listOf("Mainnet", "Testnet", "Regtest", "Signet"),
        )

    val NODE =
        ClassDefinition(
            name = "Node",
            label = "Bitcoin Node",
            description = "A computer running Bitcoin software that validates and relays transactions",
            examples = listOf("Bitcoin Core full node", "BTCD node", "Floresta node", "KNOTS node"),
        )

    val WALLET =
        ClassDefinition(
            name = "Wallet",
            label = "Bitcoin Wallet",
            description = "Software that manages private keys and facilitates Bitcoin transactions",
            examples = listOf("Hardware wallet", "Mobile wallet", "Desktop wallet", "Web wallet"),
        )

    val MINING_POOL =
        ClassDefinition(
            name = "MiningPool",
            label = "Mining Pool",
            description = "A group of miners who combine their computational resources to mine blocks",
            examples = listOf("Antpool", "F2Pool", "Slush Pool"),
        )

    // ============================================================================
    // CONSENSUS AND PROTOCOL CLASSES
    // ============================================================================

    val CONSENSUS_RULE =
        ClassDefinition(
            name = "ConsensusRule",
            label = "Consensus Rule",
            description = "Protocol rules that all Bitcoin nodes must follow to maintain network agreement",
            examples = listOf("Block size limit", "Difficulty adjustment", "Halving schedule", "Script validation rules"),
        )

    val PROTOCOL_VERSION =
        ClassDefinition(
            name = "ProtocolVersion",
            label = "Protocol Version",
            description = "A specific version of the Bitcoin protocol with defined features and rules",
            examples = listOf("BIP-141 (SegWit)", "BIP-340 (Taproot)", "Legacy protocol"),
        )

    // ============================================================================
    // SPECIALIZED TRANSACTION TYPES (SUBCLASSES)
    // ============================================================================

    val COINBASE_TRANSACTION =
        ClassDefinition(
            name = "CoinbaseTransaction",
            label = "Coinbase Transaction",
            description = "The first transaction in a block that creates new bitcoins as mining reward",
            examples = listOf("Genesis block coinbase", "Block reward transaction"),
            superClasses = listOf(TRANSACTION),
        )

    val SEGWIT_TRANSACTION =
        ClassDefinition(
            name = "SegWitTransaction",
            label = "Segregated Witness Transaction",
            description = "Transaction format that separates signature data to increase block capacity",
            examples = listOf("Native SegWit transaction", "SegWit transaction"),
            superClasses = listOf(TRANSACTION),
        )

    val MULTISIG_TRANSACTION =
        ClassDefinition(
            name = "MultisigTransaction",
            label = "Multi-signature Transaction",
            description = "Transaction requiring multiple signatures to authorize spending",
            examples = listOf("2-of-3 multisig", "Corporate treasury transaction"),
            superClasses = listOf(TRANSACTION),
        )

    // ============================================================================
    // SPECIALIZED ADDRESS TYPES (SUBCLASSES)
    // ============================================================================

    val P2PKH_ADDRESS =
        ClassDefinition(
            name = "P2PKHAddress",
            label = "Pay to Public Key Hash Address",
            description = "Legacy Bitcoin address format that pays to a public key hash",
            examples = listOf("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa"),
            superClasses = listOf(ADDRESS),
        )

    val P2SH_ADDRESS =
        ClassDefinition(
            name = "P2SHAddress",
            label = "Pay to Script Hash Address",
            description = "Address format that pays to a hash of a script, enabling complex conditions",
            examples = listOf("3J98t1WpEZ73CNmQviecrnyiWrnqRhWNLy"),
            superClasses = listOf(ADDRESS),
        )

    val P2WPKH_ADDRESS =
        ClassDefinition(
            name = "P2WPKHAddress",
            label = "Pay to Witness Public Key Hash Address",
            description = "Native SegWit address format using bech32 encoding",
            examples = listOf("bc1qw508d6qejxtdg4y5r3zarvary0c5xw7kv8f3t4"),
            superClasses = listOf(ADDRESS),
        )

    val P2WSH_ADDRESS =
        ClassDefinition(
            name = "P2WSHAddress",
            label = "Pay to Witness Script Hash Address",
            description = "Native SegWit script address format using bech32 encoding",
            examples = listOf("bc1qrp33g0w5c5txsp9arysrx4k6zdkfs4nce4xj0gdcccefvpysxf3qccfmv3"),
            superClasses = listOf(ADDRESS),
        )

    val P2TR_ADDRESS =
        ClassDefinition(
            name = "P2TRAddress",
            label = "Pay to Taproot Address",
            description = "Taproot address format using bech32m encoding for enhanced privacy and flexibility",
            examples = listOf("bc1p5d7rjq7g6rdk2yhzks9smlaqtedr4dekq08ge8ztwac72sfr9rusxg3297"),
            superClasses = listOf(ADDRESS),
        )

    // ============================================================================
    // SPECIALIZED NODE TYPES (SUBCLASSES)
    // ============================================================================

    val FULL_NODE =
        ClassDefinition(
            name = "FullNode",
            label = "Full Node",
            description = "A Bitcoin node that downloads, validates, and stores the entire blockchain",
            examples = listOf("Bitcoin Core node", "BTCD Node", "Bitcoin KNOTS node"),
            superClasses = listOf(NODE),
        )

    val LIGHT_NODE =
        ClassDefinition(
            name = "LightNode",
            label = "Light Node (SPV)",
            description = "A lightweight Bitcoin client that only downloads block headers and relevant transactions",
            examples = listOf("Electrum client", "Mobile wallet node"),
            superClasses = listOf(ADDRESS),
        )

    // ============================================================================
    // ALL CLASSES REGISTRY
    // ============================================================================

    /**
     * Complete list of all Bitcoin classes for iteration and validation
     */
    val ALL_CLASSES =
        listOf(
            // Core structure
            BLOCKCHAIN,
            BLOCK,
            TRANSACTION,
            // Transaction components
            TRANSACTION_INPUT,
            TRANSACTION_OUTPUT,
            OUTPOINT,
            UTXO,
            // Cryptography and scripts
            SCRIPT,
            SCRIPT_PUB_KEY,
            SCRIPT_SIG,
            CRYPTOGRAPHIC_PRIMITIVE,
            // Address and identity
            ADDRESS,
            PUBLIC_KEY,
            PRIVATE_KEY,
            // Network and infrastructure
            NETWORK,
            NODE,
            WALLET,
            MINING_POOL,
            // Consensus and protocol
            CONSENSUS_RULE,
            PROTOCOL_VERSION,
            // Specialized transactions
            COINBASE_TRANSACTION,
            SEGWIT_TRANSACTION,
            MULTISIG_TRANSACTION,
            // Specialized addresses
            P2PKH_ADDRESS,
            P2SH_ADDRESS,
            P2WPKH_ADDRESS,
            P2WSH_ADDRESS,
            P2TR_ADDRESS,
            // Specialized nodes
            FULL_NODE,
            LIGHT_NODE,
        )

    /**
     * Get classes organized by category for better navigation
     */
    fun getClassesByCategory(): Map<String, List<ClassDefinition>> =
        mapOf(
            "Core Blockchain Structure" to listOf(BLOCKCHAIN, BLOCK, TRANSACTION),
            "Transaction Components" to listOf(TRANSACTION_INPUT, TRANSACTION_OUTPUT, OUTPOINT, UTXO),
            "Cryptography and Scripts" to listOf(SCRIPT, SCRIPT_PUB_KEY, SCRIPT_SIG, CRYPTOGRAPHIC_PRIMITIVE),
            "Address and Identity" to listOf(ADDRESS, PUBLIC_KEY, PRIVATE_KEY),
            "Network and Infrastructure" to listOf(NETWORK, NODE, WALLET, MINING_POOL),
            "Consensus and Protocol" to listOf(CONSENSUS_RULE, PROTOCOL_VERSION),
            "Specialized Transactions" to listOf(COINBASE_TRANSACTION, SEGWIT_TRANSACTION, MULTISIG_TRANSACTION),
            "Specialized Addresses" to listOf(P2PKH_ADDRESS, P2SH_ADDRESS, P2WPKH_ADDRESS, P2WSH_ADDRESS, P2TR_ADDRESS),
        )

    /**
     * Validate class hierarchy consistency
     */
    fun validateHierarchy(): ValidationResult {
        val errors = mutableListOf<String>()

        // Check that all superclass references exist
        ALL_CLASSES.forEach { classDefinition ->
            classDefinition.superClasses.forEach { superClass ->
                val superClassExists = ALL_CLASSES.any { it.name == superClass.name }
                if (!superClassExists) {
                    errors.add("Class '${classDefinition.name}' references non-existent superclass '${superClass.name}'")
                }
            }
        }

        // Check for circular dependencies (basic check)
        ALL_CLASSES.forEach { classDefinition ->
            if (classDefinition.superClasses.contains(classDefinition)) {
                errors.add("Class '${classDefinition.name}' has itself as a superclass")
            }
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            message = if (errors.isEmpty()) "Class hierarchy is valid" else "Class hierarchy has errors",
            errors = errors,
        )
    }
}

/**
 * Result of validation operations
 */
data class ValidationResult(
    val isValid: Boolean,
    val message: String,
    val errors: List<String> = emptyList(),
)
