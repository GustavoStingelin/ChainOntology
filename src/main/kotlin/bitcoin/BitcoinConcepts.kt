package bitcoin

/**
 * Bitcoin Concepts and Constants
 *
 * This file defines the core Bitcoin concepts, their descriptions, and relationships
 * in a human-readable format. These definitions form the foundation of the Bitcoin ontology.
 */

object BitcoinNamespace {
    const val URI = "https://127.0.0.1#"
    const val PREFIX = "btc"
}

/**
 * Core Bitcoin entity types with human-readable descriptions
 */
object BitcoinEntityTypes {
    data class EntityDefinition(
        val name: String,
        val label: String,
        val description: String,
        val examples: List<String> = emptyList(),
    )

    // Fundamental Bitcoin building blocks
    val BLOCKCHAIN =
        EntityDefinition(
            name = "Blockchain",
            label = "Bitcoin Blockchain",
            description = "A distributed, immutable ledger containing all Bitcoin transactions since the genesis block",
            examples = listOf("Bitcoin mainnet", "Bitcoin testnet"),
        )

    val BLOCK =
        EntityDefinition(
            name = "Block",
            label = "Block",
            description = "A collection of verified transactions bundled together with a proof-of-work solution",
            examples = listOf("Genesis block", "Block #100000", "Latest block"),
        )

    val TRANSACTION =
        EntityDefinition(
            name = "Transaction",
            label = "Bitcoin Transaction",
            description = "A digitally signed transfer of Bitcoin value from inputs to outputs",
            examples = listOf("Coinbase transaction", "Regular transfer", "Multi-signature transaction"),
        )

    val ADDRESS =
        EntityDefinition(
            name = "Address",
            label = "Bitcoin Address",
            description = "A unique identifier derived from a public key where Bitcoin can be received",
            examples = listOf("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "3J98t1WpEZ73CNmQviecrnyiWrnqRhWNLy"),
        )

    val UTXO =
        EntityDefinition(
            name = "UTXO",
            label = "Unspent Transaction Output",
            description = "An output from a previous transaction that can be spent as input in a new transaction",
            examples = listOf("Coinbase UTXO", "Change output", "Payment output"),
        )

    // Bitcoin network and infrastructure
    val MINING =
        EntityDefinition(
            name = "Mining",
            label = "Bitcoin Mining",
            description = "The process of creating new blocks by solving proof-of-work puzzles",
            examples = listOf("Solo mining", "Pool mining", "ASIC mining"),
        )

    val NODE =
        EntityDefinition(
            name = "Node",
            label = "Bitcoin Node",
            description = "A computer running Bitcoin software that validates and relays transactions",
            examples = listOf("Bitcoin Core full node", "Electrum lightweight client"),
        )

    val WALLET =
        EntityDefinition(
            name = "Wallet",
            label = "Bitcoin Wallet",
            description = "Software that manages private keys and facilitates Bitcoin transactions",
            examples = listOf("Hardware wallet", "Mobile wallet", "Desktop wallet"),
        )

    val SCRIPT =
        EntityDefinition(
            name = "Script",
            label = "Bitcoin Script",
            description = "A simple programming language used to define spending conditions for Bitcoin",
            examples = listOf("P2PKH script", "P2SH script", "Multi-signature script"),
        )

    // Components used within transactions
    val TRANSACTION_INPUT =
        EntityDefinition(
            name = "TransactionInput",
            label = "Transaction Input",
            description = "A reference to a previous transaction output being spent",
            examples = listOf("Coinbase input", "Standard input"),
        )

    val TRANSACTION_OUTPUT =
        EntityDefinition(
            name = "TransactionOutput",
            label = "Transaction Output",
            description = "A new output created by a transaction that may later be spent",
            examples = listOf("Payment output", "Change output"),
        )

    val OUTPOINT =
        EntityDefinition(
            name = "Outpoint",
            label = "Outpoint",
            description = "A pair (txid, index) identifying a specific previous transaction output",
            examples = listOf("(txid=..., index=0)"),
        )

    val SCRIPT_PUB_KEY =
        EntityDefinition(
            name = "ScriptPubKey",
            label = "ScriptPubKey",
            description = "The locking script that defines spending conditions for a transaction output",
            examples = listOf("P2PKH", "P2SH", "P2WPKH"),
        )

    // Bitcoin protocol and rules
    val CONSENSUS_RULE =
        EntityDefinition(
            name = "ConsensusRule",
            label = "Consensus Rule",
            description = "Protocol rules that all Bitcoin nodes must follow to maintain network agreement",
            examples = listOf("Block size limit", "Difficulty adjustment", "Halving schedule"),
        )

    val CRYPTOGRAPHY =
        EntityDefinition(
            name = "Cryptography",
            label = "Cryptographic Primitive",
            description = "Mathematical functions and algorithms that secure Bitcoin transactions",
            examples = listOf("SHA-256 hashing", "ECDSA signatures", "Merkle trees"),
        )

    val NETWORK =
        EntityDefinition(
            name = "Network",
            label = "Bitcoin Network",
            description = "The peer-to-peer network that connects Bitcoin nodes worldwide",
            examples = listOf("Mainnet", "Testnet", "Regtest"),
        )

    // All entity types for easy iteration
    val ALL_ENTITIES =
        listOf(
            BLOCKCHAIN,
            BLOCK,
            TRANSACTION,
            ADDRESS,
            UTXO,
            MINING,
            NODE,
            WALLET,
            SCRIPT,
            TRANSACTION_INPUT,
            TRANSACTION_OUTPUT,
            OUTPOINT,
            SCRIPT_PUB_KEY,
            CONSENSUS_RULE,
            CRYPTOGRAPHY,
            NETWORK,
        )
}

/**
 * Bitcoin relationships that connect different entities
 */
object BitcoinRelationships {
    data class RelationshipDefinition(
        val name: String,
        val label: String,
        val description: String,
        val domainEntity: String,
        val rangeEntity: String,
        val examples: List<String> = emptyList(),
    )

    // Object properties (relationships between entities)
    val CONTAINS =
        RelationshipDefinition(
            name = "contains",
            label = "contains",
            description = "Generic containment relation (collection → members, aggregate → parts)",
            domainEntity = "Thing",
            rangeEntity = "Thing",
            examples =
                listOf(
                    "Blockchain contains blocks",
                    "Block contains transactions",
                    "Transaction contains inputs/outputs",
                ),
        )

    val FOLLOWS =
        RelationshipDefinition(
            name = "follows",
            label = "follows",
            description = "Establishes chronological order between blocks",
            domainEntity = "Block",
            rangeEntity = "Block",
            examples = listOf("Block 100001 follows block 100000"),
        )

    val HAS =
        RelationshipDefinition(
            name = "has",
            label = "has",
            description = "Generic compositional/property relation to attach parts or attributes",
            domainEntity = "Thing",
            rangeEntity = "Thing",
            examples =
                listOf(
                    "Input has previousOutpoint",
                    "Output has ScriptPubKey",
                ),
        )

    val VALIDATES =
        RelationshipDefinition(
            name = "validates",
            label = "validates",
            description = "A node verifies the correctness of a transaction",
            domainEntity = "Node",
            rangeEntity = "Transaction",
            examples = listOf("Full node validates incoming transaction"),
        )

    val MINES =
        RelationshipDefinition(
            name = "mines",
            label = "mines",
            description = "A miner creates a new block through proof-of-work",
            domainEntity = "Node",
            rangeEntity = "Block",
            examples = listOf("Mining pool mines block 750000"),
        )

    val BROADCASTS =
        RelationshipDefinition(
            name = "broadcasts",
            label = "broadcasts",
            description = "A node propagates a transaction across the network",
            domainEntity = "Node",
            rangeEntity = "Transaction",
            examples = listOf("Node broadcasts new transaction to peers"),
        )

    val SIGNS =
        RelationshipDefinition(
            name = "signs",
            label = "signs",
            description = "A wallet cryptographically signs a transaction",
            domainEntity = "Wallet",
            rangeEntity = "Transaction",
            examples = listOf("Wallet signs outgoing payment"),
        )

    val SECURES =
        RelationshipDefinition(
            name = "secures",
            label = "secures",
            description = "Cryptographic primitives provide security for Bitcoin entities",
            domainEntity = "Cryptography",
            rangeEntity = "Thing", // Generic to allow securing multiple entity types
            examples = listOf("SHA-256 secures block headers", "ECDSA secures transactions"),
        )

    val SENDS_TO =
        RelationshipDefinition(
            name = "sendsTo",
            label = "sends to",
            description = "A transaction sends Bitcoin to an address",
            domainEntity = "Transaction",
            rangeEntity = "Address",
            examples = listOf("Transaction sends to 1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa"),
        )

    val CONTROLS =
        RelationshipDefinition(
            name = "controls",
            label = "controls",
            description = "A wallet controls and manages addresses",
            domainEntity = "Wallet",
            rangeEntity = "Address",
            examples = listOf("Hardware wallet controls multiple addresses"),
        )

    val CONNECTS_TO =
        RelationshipDefinition(
            name = "connectsTo",
            label = "connects to",
            description = "A node connects to a specific network",
            domainEntity = "Node",
            rangeEntity = "Network",
            examples = listOf("Full node connects to mainnet"),
        )

    val CREATES_UTXO =
        RelationshipDefinition(
            name = "createsUTXO",
            label = "creates UTXO",
            description = "A transaction output creates a UTXO",
            domainEntity = "TransactionOutput",
            rangeEntity = "UTXO",
            examples = listOf("Payment output creates spendable UTXO"),
        )

    val SPENDS_FROM =
        RelationshipDefinition(
            name = "spendsFrom",
            label = "spends from",
            description = "A transaction input spends from an address",
            domainEntity = "TransactionInput",
            rangeEntity = "Address",
            examples = listOf("Input spends from previous output address"),
        )

    val APPLIES_TO =
        RelationshipDefinition(
            name = "appliesTo",
            label = "applies to",
            description = "A consensus rule applies to a specific network",
            domainEntity = "ConsensusRule",
            rangeEntity = "Network",
            examples = listOf("Block size limit applies to mainnet"),
        )

    val REFERENCES =
        RelationshipDefinition(
            name = "references",
            label = "references",
            description = "An outpoint references a specific transaction output",
            domainEntity = "Outpoint",
            rangeEntity = "TransactionOutput",
            examples = listOf("Outpoint references previous transaction output"),
        )

    // All relationships for easy iteration
    val ALL_RELATIONSHIPS =
        listOf(
            CONTAINS,
            FOLLOWS,
            HAS,
            VALIDATES,
            MINES,
            BROADCASTS,
            SIGNS,
            SECURES,
            SENDS_TO,
            CONTROLS,
            CONNECTS_TO,
            CREATES_UTXO,
            SPENDS_FROM,
            APPLIES_TO,
            REFERENCES,
        )
}

/**
 * Bitcoin properties (attributes) that entities can have
 */
object BitcoinProperties {
    data class PropertyDefinition(
        val name: String,
        val label: String,
        val description: String,
        val dataType: String,
        val applicableEntities: List<String>,
        val examples: List<String> = emptyList(),
    )

    val HASH =
        PropertyDefinition(
            name = "hash",
            label = "hash",
            description = "A cryptographic hash that uniquely identifies the entity",
            dataType = "String",
            applicableEntities = listOf("Block", "Transaction"),
            examples = listOf("000000000019d6689c085ae165831e934ff763ae46a2a6c172b3f1b60a8ce26f"),
        )

    val HEIGHT =
        PropertyDefinition(
            name = "height",
            label = "height",
            description = "The position of a block in the blockchain (genesis = 0)",
            dataType = "Integer",
            applicableEntities = listOf("Block"),
            examples = listOf("0", "100000", "750000"),
        )

    val TIMESTAMP =
        PropertyDefinition(
            name = "timestamp",
            label = "timestamp",
            description = "When the entity was created (Unix timestamp)",
            dataType = "DateTime",
            applicableEntities = listOf("Block", "Transaction"),
            examples = listOf("2009-01-03T18:15:05Z"),
        )

    val DIFFICULTY =
        PropertyDefinition(
            name = "difficulty",
            label = "difficulty",
            description = "Mining difficulty when the block was mined",
            dataType = "Double",
            applicableEntities = listOf("Block"),
            examples = listOf("1.0", "16847561611896.0"),
        )

    val VALUE =
        PropertyDefinition(
            name = "value",
            label = "value",
            description = "The amount of Bitcoin in satoshis",
            dataType = "Decimal",
            applicableEntities = listOf("UTXO", "Transaction"),
            examples = listOf("5000000000", "21000000"),
        )

    val NONCE =
        PropertyDefinition(
            name = "nonce",
            label = "nonce",
            description = "The proof-of-work solution for the block",
            dataType = "Integer",
            applicableEntities = listOf("Block"),
            examples = listOf("2083236893"),
        )

    val VERSION =
        PropertyDefinition(
            name = "version",
            label = "version",
            description = "The protocol version used",
            dataType = "Integer",
            applicableEntities = listOf("Block", "Transaction"),
            examples = listOf("1", "2", "0x20000000"),
        )

    val MERKLE_ROOT =
        PropertyDefinition(
            name = "merkleRoot",
            label = "merkle root",
            description = "The root hash of the transaction merkle tree",
            dataType = "String",
            applicableEntities = listOf("Block"),
            examples = listOf("4a5e1e4baab89f3a32518a88c31bc87f618f76673e2cc77ab2127b7afdeda33b"),
        )

    val PREVIOUS_BLOCK_HASH =
        PropertyDefinition(
            name = "previousBlockHash",
            label = "previous block hash",
            description = "Hash of the previous block in the chain",
            dataType = "String",
            applicableEntities = listOf("Block"),
            examples = listOf("0000000000000000000000000000000000000000000000000000000000000000"),
        )

    val TRANSACTION_COUNT =
        PropertyDefinition(
            name = "transactionCount",
            label = "transaction count",
            description = "Number of transactions in the block",
            dataType = "Integer",
            applicableEntities = listOf("Block"),
            examples = listOf("1", "2500", "3200"),
        )

    val BLOCK_SIZE =
        PropertyDefinition(
            name = "blockSize",
            label = "block size",
            description = "Size of the block in bytes",
            dataType = "Integer",
            applicableEntities = listOf("Block"),
            examples = listOf("285", "1000000"),
        )

    val LOCK_TIME =
        PropertyDefinition(
            name = "lockTime",
            label = "lock time",
            description = "Earliest time or block when transaction can be included",
            dataType = "Integer",
            applicableEntities = listOf("Transaction"),
            examples = listOf("0", "500000"),
        )

    val INPUT_COUNT =
        PropertyDefinition(
            name = "inputCount",
            label = "input count",
            description = "Number of inputs in the transaction",
            dataType = "Integer",
            applicableEntities = listOf("Transaction"),
            examples = listOf("1", "2", "100"),
        )

    val OUTPUT_COUNT =
        PropertyDefinition(
            name = "outputCount",
            label = "output count",
            description = "Number of outputs in the transaction",
            dataType = "Integer",
            applicableEntities = listOf("Transaction"),
            examples = listOf("1", "2", "50"),
        )

    val FEE =
        PropertyDefinition(
            name = "fee",
            label = "transaction fee",
            description = "Fee paid for transaction processing in satoshis",
            dataType = "Integer",
            applicableEntities = listOf("Transaction"),
            examples = listOf("1000", "5000", "50000"),
        )

    val CONFIRMATIONS =
        PropertyDefinition(
            name = "confirmations",
            label = "confirmations",
            description = "Number of blocks confirming this UTXO",
            dataType = "Integer",
            applicableEntities = listOf("UTXO"),
            examples = listOf("0", "6", "100"),
        )

    val SPENDABLE =
        PropertyDefinition(
            name = "spendable",
            label = "spendable",
            description = "Whether this UTXO can currently be spent",
            dataType = "Boolean",
            applicableEntities = listOf("UTXO"),
            examples = listOf("true", "false"),
        )

    val ADDRESS_TYPE =
        PropertyDefinition(
            name = "addressType",
            label = "address type",
            description = "The format/type of the Bitcoin address",
            dataType = "String",
            applicableEntities = listOf("Address"),
            examples = listOf("P2PKH", "P2SH", "P2WPKH", "P2WSH", "P2TR"),
        )

    val PUBLIC_KEY =
        PropertyDefinition(
            name = "publicKey",
            label = "public key",
            description = "The public key associated with this address",
            dataType = "String",
            applicableEntities = listOf("Address"),
            examples =
                listOf(
                    "04678afdb0fe5548271967f1a67130b7105cd6a828e03909a67962e0ea1f61deb649f6bc3f4cef38c4f35504e51ec112de5c384df7ba0b8d578a4c702b6bf11d5f",
                ),
        )

    // All properties for easy iteration
    val ALL_PROPERTIES =
        listOf(
            HASH,
            HEIGHT,
            TIMESTAMP,
            DIFFICULTY,
            VALUE,
            NONCE,
            VERSION,
            MERKLE_ROOT,
            PREVIOUS_BLOCK_HASH,
            TRANSACTION_COUNT,
            BLOCK_SIZE,
            LOCK_TIME,
            INPUT_COUNT,
            OUTPUT_COUNT,
            FEE,
            CONFIRMATIONS,
            SPENDABLE,
            ADDRESS_TYPE,
            PUBLIC_KEY,
        )
}
