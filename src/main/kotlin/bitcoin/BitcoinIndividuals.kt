package bitcoin

/**
 * Bitcoin OWL2 Individuals Definition
 *
 * This file defines concrete instances (Individuals) in the Bitcoin ontology.
 * Individuals are specific, real-world examples of the abstract classes defined
 * in BitcoinClasses.kt.
 *
 * Following OWL2 specification:
 * - Individuals are concrete instances of Classes
 * - Individuals can have property values (both ObjectProperty and DatatypeProperty)
 * - Individuals represent actual entities in the Bitcoin ecosystem
 *
 * Examples: Genesis Block, Satoshi's first transaction, famous addresses, etc.
 */

import ontology.createIndividual
import org.apache.jena.datatypes.xsd.XSDDatatype
import org.apache.jena.ontology.Individual
import org.apache.jena.ontology.OntModel

/**
 * Famous Bitcoin blocks that serve as important examples
 */
object BitcoinBlocks {
    data class BlockDefinition(
        val name: String,
        val label: String,
        val description: String,
        val hash: String,
        val height: Int,
        val timestamp: String,
        val nonce: Long,
        val difficulty: Double,
        val significance: String,
    )

    val GENESIS_BLOCK =
        BlockDefinition(
            name = "GenesisBlock",
            label = "Genesis Block",
            description = "The first block in the Bitcoin blockchain, created by Satoshi Nakamoto",
            hash = "000000000019d6689c085ae165831e934ff763ae46a2a6c172b3f1b60a8ce26f",
            height = 0,
            timestamp = "2009-01-03T18:15:05Z",
            nonce = 2083236893L,
            difficulty = 1.0,
            significance = "Birth of Bitcoin - contains the famous newspaper headline about bank bailouts",
        )

    val BLOCK_100K =
        BlockDefinition(
            name = "Block100000",
            label = "Block 100,000",
            description = "Milestone block celebrating Bitcoin's early growth",
            hash = "000000000003ba27aa200b1cecaad478d2b00432346c3f1f3986da1afd33e506",
            height = 100000,
            timestamp = "2010-12-29T11:57:43Z",
            nonce = 274148111L,
            difficulty = 14484.16236123,
            significance = "First major height milestone, showing Bitcoin's sustained operation",
        )

    val PIZZA_BLOCK =
        BlockDefinition(
            name = "PizzaBlock",
            label = "Bitcoin Pizza Block",
            description = "Block containing the famous pizza transaction - first real-world Bitcoin purchase",
            hash = "00000000152340ca42227603908689183edc47355204e7aca59383b0aaac1fd8",
            height = 57043,
            timestamp = "2010-05-22T19:17:26Z",
            nonce = 1573057331L,
            difficulty = 157.41616767,
            significance = "Contains transaction proving Bitcoin's real-world value (10,000 BTC for 2 pizzas)",
        )

    fun getAllBlocks(): List<BlockDefinition> = listOf(GENESIS_BLOCK, BLOCK_100K, PIZZA_BLOCK)
}

/**
 * Important Bitcoin transactions that demonstrate key concepts
 */
object BitcoinTransactions {
    data class TransactionDefinition(
        val name: String,
        val label: String,
        val description: String,
        val hash: String?,
        val version: Int,
        val significance: String,
        val transactionType: String,
    )

    val FIRST_COINBASE =
        TransactionDefinition(
            name = "FirstCoinbaseTransaction",
            label = "First Coinbase Transaction",
            description = "The coinbase transaction in the Genesis Block that created the first 50 Bitcoin",
            hash = "4a5e1e4baab89f3a32518a88c31bc87f618f76673e2cc77ab2127b7afdeda33b",
            version = 1,
            significance = "Created the first Bitcoin, though these coins are unspendable",
            transactionType = "Coinbase",
        )

    val PIZZA_TRANSACTION =
        TransactionDefinition(
            name = "PizzaTransaction",
            label = "Bitcoin Pizza Transaction",
            description = "The transaction that paid 10,000 BTC for two pizzas - first commercial Bitcoin use",
            hash = null, // Simplified for this example
            version = 1,
            significance = "Established Bitcoin's real-world value and commercial viability",
            transactionType = "Commercial Payment",
        )

    val HAL_FINNEY_TX =
        TransactionDefinition(
            name = "HalFinneyTransaction",
            label = "First Bitcoin Transaction",
            description = "The first Bitcoin transaction sent from Satoshi to Hal Finney",
            hash = null, // Simplified for this example
            version = 1,
            significance = "First person-to-person Bitcoin transfer, proving the system worked",
            transactionType = "Peer-to-peer Transfer",
        )

    fun getAllTransactions(): List<TransactionDefinition> = listOf(FIRST_COINBASE, PIZZA_TRANSACTION, HAL_FINNEY_TX)
}

/**
 * Bitcoin consensus rules that govern the network
 */
object BitcoinConsensusRules {
    data class ConsensusRuleDefinition(
        val name: String,
        val label: String,
        val description: String,
        val ruleType: String,
        val value: String?,
        val importance: String,
    )

    val MAX_BLOCK_SIZE =
        ConsensusRuleDefinition(
            name = "MaxBlockSize",
            label = "Maximum Block Size",
            description = "Limits block size to 1MB (pre-SegWit) to control network bandwidth and storage",
            ruleType = "Resource Limit",
            value = "1MB",
            importance = "Critical - prevents spam and maintains decentralization",
        )

    val HALVING_RULE =
        ConsensusRuleDefinition(
            name = "HalvingRule",
            label = "Block Reward Halving",
            description = "Mining reward halves every 210,000 blocks (~4 years) to control inflation",
            ruleType = "Economic Policy",
            value = "50 → 25 → 12.5 → 6.25 → 3.125...",
            importance = "Controls Bitcoin supply and maintains scarcity",
        )

    val DIFFICULTY_ADJUSTMENT =
        ConsensusRuleDefinition(
            name = "DifficultyAdjustment",
            label = "Mining Difficulty Adjustment",
            description = "Mining difficulty adjusts every 2016 blocks to maintain 10-minute block times",
            ruleType = "Network Stability",
            value = "Every 2016 blocks",
            importance = "Ensures consistent block production regardless of mining power changes",
        )

    val MAX_SUPPLY =
        ConsensusRuleDefinition(
            name = "MaxSupply",
            label = "Maximum Bitcoin Supply",
            description = "Total Bitcoin supply capped at 21 million to ensure scarcity",
            ruleType = "Economic Policy",
            value = "21,000,000 BTC",
            importance = "Fundamental to Bitcoin's value proposition as digital gold",
        )

    val TARGET_BLOCK_TIME =
        ConsensusRuleDefinition(
            name = "TargetBlockTime",
            label = "Target Block Time",
            description = "Network aims for 10-minute average intervals between blocks",
            ruleType = "Network Timing",
            value = "10 minutes",
            importance = "Balances transaction confirmation speed with network security",
        )

    fun getAllRules(): List<ConsensusRuleDefinition> =
        listOf(
            MAX_BLOCK_SIZE,
            HALVING_RULE,
            DIFFICULTY_ADJUSTMENT,
            MAX_SUPPLY,
            TARGET_BLOCK_TIME,
        )
}

/**
 * Cryptographic primitives used in Bitcoin
 */
object BitcoinCryptography {
    data class CryptographicPrimitiveDefinition(
        val name: String,
        val label: String,
        val description: String,
        val purpose: String,
        val algorithm: String,
        val usage: List<String>,
    )

    val DOUBLE_SHA256 =
        CryptographicPrimitiveDefinition(
            name = "DoubleSHA256",
            label = "Double SHA-256",
            description = "Applies SHA-256 hash function twice: SHA256(SHA256(data))",
            purpose = "Block and transaction hashing",
            algorithm = "SHA-256",
            usage = listOf("Block headers", "Transaction IDs", "Merkle tree construction"),
        )

    val SECP256K1 =
        CryptographicPrimitiveDefinition(
            name = "Secp256k1",
            label = "secp256k1 Elliptic Curve",
            description = "The specific elliptic curve used for Bitcoin digital signatures",
            purpose = "Digital signatures and key generation",
            algorithm = "ECDSA over secp256k1",
            usage = listOf("Private/public key pairs", "Transaction signatures", "Address derivation"),
        )

    val RIPEMD160 =
        CryptographicPrimitiveDefinition(
            name = "RIPEMD160",
            label = "RIPEMD-160 Hash",
            description = "160-bit cryptographic hash function used in address generation",
            purpose = "Address creation from public keys",
            algorithm = "RIPEMD-160",
            usage = listOf("Bitcoin address generation", "Script hashing"),
        )

    val MERKLE_TREE =
        CryptographicPrimitiveDefinition(
            name = "MerkleTree",
            label = "Merkle Tree",
            description = "Binary hash tree structure for efficient transaction verification",
            purpose = "Efficient block verification and SPV proofs",
            algorithm = "Binary hash tree with SHA-256",
            usage = listOf("Block transaction organization", "SPV proofs", "Transaction verification"),
        )

    fun getAllPrimitives(): List<CryptographicPrimitiveDefinition> =
        listOf(
            DOUBLE_SHA256,
            SECP256K1,
            RIPEMD160,
            MERKLE_TREE,
        )
}

/**
 * Bitcoin network types and configurations
 */
object BitcoinNetworks {
    data class NetworkDefinition(
        val name: String,
        val label: String,
        val description: String,
        val purpose: String,
        val port: Int,
        val features: List<String>,
    )

    val MAINNET =
        NetworkDefinition(
            name = "Mainnet",
            label = "Bitcoin Mainnet",
            description = "The primary Bitcoin network where real transactions occur",
            purpose = "Production Bitcoin network",
            port = 8333,
            features = listOf("Real Bitcoin", "Full security", "Global consensus"),
        )

    val TESTNET =
        NetworkDefinition(
            name = "Testnet",
            label = "Bitcoin Testnet",
            description = "Test network for Bitcoin development with worthless test coins",
            purpose = "Development and testing",
            port = 18333,
            features = listOf("Test coins", "Experimental features", "Development safe"),
        )

    val REGTEST =
        NetworkDefinition(
            name = "Regtest",
            label = "Regression Test Network",
            description = "Local test network where developers control block generation",
            purpose = "Local development and testing",
            port = 18444,
            features = listOf("Instant blocks", "Full control", "Isolated testing"),
        )

    fun getAllNetworks(): List<NetworkDefinition> = listOf(MAINNET, TESTNET, REGTEST)
}

/**
 * Factory class to create Bitcoin individuals in the ontology
 */
class BitcoinIndividualFactory(
    private val model: OntModel,
    private val structure: BitcoinOntologyStructure,
) {
    /**
     * Create all famous Bitcoin blocks as individuals
     */
    fun createBlockIndividuals(): List<Individual> =
        BitcoinBlocks.getAllBlocks().map { blockDef ->
            model.createIndividual("${BitcoinNamespace.URI}${blockDef.name}", structure.entities.block) {
                label(blockDef.label)
                comment("${blockDef.description} - ${blockDef.significance}")
                property(structure.attributes.hash, blockDef.hash)
                property(structure.attributes.height, blockDef.height)
                typedProperty(structure.attributes.timestamp, blockDef.timestamp, XSDDatatype.XSDdateTime)
                property(structure.attributes.nonce, blockDef.nonce.toInt())
                property(structure.attributes.difficulty, blockDef.difficulty)
            }
        }

    /**
     * Create important Bitcoin transactions as individuals
     */
    fun createTransactionIndividuals(): List<Individual> =
        BitcoinTransactions.getAllTransactions().map { txDef ->
            model.createIndividual("${BitcoinNamespace.URI}${txDef.name}", structure.entities.transaction) {
                label(txDef.label)
                comment("${txDef.description} - ${txDef.significance}")
                property(structure.attributes.version, txDef.version)
                // Add hash if available
                txDef.hash?.let { hash ->
                    property(structure.attributes.hash, hash)
                }
            }
        }

    /**
     * Create Bitcoin consensus rules as individuals
     */
    fun createConsensusRuleIndividuals(): List<Individual> =
        BitcoinConsensusRules.getAllRules().map { ruleDef ->
            model.createIndividual("${BitcoinNamespace.URI}${ruleDef.name}", structure.entities.consensusRule) {
                label(ruleDef.label)
                comment("${ruleDef.description} - ${ruleDef.importance}")
            }
        }

    /**
     * Create cryptographic primitives as individuals
     */
    fun createCryptographyIndividuals(): List<Individual> =
        BitcoinCryptography.getAllPrimitives().map { cryptoDef ->
            model.createIndividual("${BitcoinNamespace.URI}${cryptoDef.name}", structure.entities.cryptography) {
                label(cryptoDef.label)
                comment("${cryptoDef.description} - Used for: ${cryptoDef.purpose}")
            }
        }

    /**
     * Create Bitcoin networks as individuals
     */
    fun createNetworkIndividuals(): List<Individual> =
        BitcoinNetworks.getAllNetworks().map { netDef ->
            model.createIndividual("${BitcoinNamespace.URI}${netDef.name}", structure.entities.network) {
                label(netDef.label)
                comment("${netDef.description} - Purpose: ${netDef.purpose}")
            }
        }

    /**
     * Create all Bitcoin individuals at once
     */
    fun createAllIndividuals(): BitcoinIndividualSet =
        BitcoinIndividualSet(
            blocks = createBlockIndividuals(),
            transactions = createTransactionIndividuals(),
            consensusRules = createConsensusRuleIndividuals(),
            cryptographicPrimitives = createCryptographyIndividuals(),
            networks = createNetworkIndividuals(),
        )
}

/**
 * Container for all created Bitcoin individuals
 */
data class BitcoinIndividualSet(
    val blocks: List<Individual>,
    val transactions: List<Individual>,
    val consensusRules: List<Individual>,
    val cryptographicPrimitives: List<Individual>,
    val networks: List<Individual>,
) {
    val totalCount: Int get() =
        blocks.size + transactions.size + consensusRules.size +
            cryptographicPrimitives.size + networks.size

    fun getStatistics(): String =
        """
        |Bitcoin Individual Statistics:
        |  - Blocks: ${blocks.size}
        |  - Transactions: ${transactions.size}
        |  - Consensus Rules: ${consensusRules.size}
        |  - Cryptographic Primitives: ${cryptographicPrimitives.size}
        |  - Networks: ${networks.size}
        |  - Total Individuals: $totalCount
        """.trimMargin()
}
