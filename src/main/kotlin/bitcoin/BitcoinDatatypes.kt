package bitcoin

/**
 * Bitcoin OWL2 Datatypes Definition
 *
 * This file defines custom datatypes used in the Bitcoin ontology, following
 * OWL2 specification for datatype definitions.
 *
 * Following OWL2 specification:
 * - Datatypes define the range of literal values that can be used
 * - Datatypes can be built-in XSD types or custom defined types
 * - Datatypes provide constraints and validation for literal values
 *
 * Bitcoin-specific datatypes include formats for addresses, hashes, amounts, etc.
 */

/**
 * Data class representing an OWL2 Datatype definition
 */
data class DatatypeDefinition(
    val name: String,
    val label: String,
    val description: String,
    val baseType: String, // XSD base type like "xsd:string", "xsd:integer"
    val pattern: String? = null, // Regex pattern for validation
    val minInclusive: String? = null, // Minimum value (inclusive)
    val maxInclusive: String? = null, // Maximum value (inclusive)
    val length: Int? = null, // Exact length constraint
    val minLength: Int? = null, // Minimum length
    val maxLength: Int? = null, // Maximum length
    val examples: List<String> = emptyList(),
)

/**
 * Bitcoin-specific OWL2 Datatypes
 */
object BitcoinDatatypes {
    // ============================================================================
    // HASH AND IDENTIFIER DATATYPES
    // ============================================================================

    val SHA256_HASH =
        DatatypeDefinition(
            name = "SHA256Hash",
            label = "SHA-256 Hash",
            description = "A 256-bit SHA-256 hash value represented as 64 hexadecimal characters",
            baseType = "xsd:string",
            pattern = "^[0-9a-fA-F]{64}$",
            length = 64,
            examples =
                listOf(
                    "000000000019d6689c085ae165831e934ff763ae46a2a6c172b3f1b60a8ce26f",
                    "4a5e1e4baab89f3a32518a88c31bc87f618f76673e2cc77ab2127b7afdeda33b",
                ),
        )

    val RIPEMD160_HASH =
        DatatypeDefinition(
            name = "RIPEMD160Hash",
            label = "RIPEMD-160 Hash",
            description = "A 160-bit RIPEMD-160 hash value represented as 40 hexadecimal characters",
            baseType = "xsd:string",
            pattern = "^[0-9a-fA-F]{40}$",
            length = 40,
            examples = listOf("62e907b15cbf27d5425399ebf6f0fb50ebb88f18"),
        )

    val BLOCK_HEIGHT =
        DatatypeDefinition(
            name = "BlockHeight",
            label = "Block Height",
            description = "Non-negative integer representing a block's position in the blockchain",
            baseType = "xsd:nonNegativeInteger",
            minInclusive = "0",
            maxInclusive = "999999999", // Practical upper bound
            examples = listOf("0", "100000", "750000"),
        )

    // ============================================================================
    // BITCOIN ADDRESS DATATYPES
    // ============================================================================

    val P2PKH_ADDRESS =
        DatatypeDefinition(
            name = "P2PKHAddress",
            label = "Pay to Public Key Hash Address",
            description = "Legacy Bitcoin address starting with '1' using Base58Check encoding",
            baseType = "xsd:string",
            pattern = "^1[1-9A-HJ-NP-Za-km-z]{25,34}$",
            minLength = 25,
            maxLength = 34,
            examples = listOf("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "1BvBMSEYstWetqTFn5Au4m4GFg7xJaNVN2"),
        )

    val P2SH_ADDRESS =
        DatatypeDefinition(
            name = "P2SHAddress",
            label = "Pay to Script Hash Address",
            description = "Script address starting with '3' using Base58Check encoding",
            baseType = "xsd:string",
            pattern = "^3[1-9A-HJ-NP-Za-km-z]{25,34}$",
            minLength = 25,
            maxLength = 34,
            examples = listOf("3J98t1WpEZ73CNmQviecrnyiWrnqRhWNLy", "342ftSRCvFHfCeFFBuz4xwbeqnDw6BGUey"),
        )

    val BECH32_ADDRESS =
        DatatypeDefinition(
            name = "Bech32Address",
            label = "Bech32 SegWit Address",
            description = "Native SegWit address using bech32 encoding (P2WPKH/P2WSH)",
            baseType = "xsd:string",
            pattern = "^(bc1|tb1)[02-9ac-hj-np-z]{39,59}$",
            minLength = 42,
            maxLength = 62,
            examples =
                listOf(
                    "bc1qw508d6qejxtdg4y5r3zarvary0c5xw7kv8f3t4",
                    "bc1qrp33g0w5c5txsp9arysrx4k6zdkfs4nce4xj0gdcccefvpysxf3qccfmv3",
                ),
        )

    val BECH32M_ADDRESS =
        DatatypeDefinition(
            name = "Bech32mAddress",
            label = "Bech32m Taproot Address",
            description = "Taproot address using bech32m encoding (P2TR)",
            baseType = "xsd:string",
            pattern = "^(bc1p|tb1p)[02-9ac-hj-np-z]{58}$",
            length = 62,
            examples = listOf("bc1p5d7rjq7g6rdk2yhzks9smlaqtedr4dekq08ge8ztwac72sfr9rusxg3297"),
        )

    // ============================================================================
    // BITCOIN AMOUNT DATATYPES
    // ============================================================================

    val SATOSHI_AMOUNT =
        DatatypeDefinition(
            name = "SatoshiAmount",
            label = "Amount in Satoshis",
            description = "Bitcoin amount in satoshis (1 BTC = 100,000,000 satoshis)",
            baseType = "xsd:nonNegativeInteger",
            minInclusive = "0",
            maxInclusive = "2100000000000000", // 21M BTC in satoshis
            examples = listOf("0", "100000000", "5000000000", "2100000000000000"),
        )

    val BTC_AMOUNT =
        DatatypeDefinition(
            name = "BTCAmount",
            label = "Amount in BTC",
            description = "Bitcoin amount in BTC with up to 8 decimal places precision",
            baseType = "xsd:decimal",
            pattern = "^[0-9]+(\\.[0-9]{1,8})?$",
            minInclusive = "0",
            maxInclusive = "21000000",
            examples = listOf("0", "0.00000001", "1.0", "50.0", "21000000"),
        )

    val TRANSACTION_FEE =
        DatatypeDefinition(
            name = "TransactionFee",
            label = "Transaction Fee",
            description = "Transaction fee in satoshis, typically small positive value",
            baseType = "xsd:positiveInteger",
            minInclusive = "0",
            maxInclusive = "2100000000000000",
            examples = listOf("1000", "5000", "50000"),
        )

    // ============================================================================
    // CRYPTOGRAPHIC KEY DATATYPES
    // ============================================================================

    val PRIVATE_KEY_WIF =
        DatatypeDefinition(
            name = "PrivateKeyWIF",
            label = "Private Key (Wallet Import Format)",
            description = "Bitcoin private key in Wallet Import Format (Base58Check encoded)",
            baseType = "xsd:string",
            pattern = "^[5KL][1-9A-HJ-NP-Za-km-z]{50,51}$",
            minLength = 50,
            maxLength = 51,
            examples = listOf("5HueCGU8rMjxEXxiPuD5BDku4MkFqeZyd4dZ1jvhTVqvbTLvyTJ"),
        )

    val PUBLIC_KEY_HEX =
        DatatypeDefinition(
            name = "PublicKeyHex",
            label = "Public Key (Hexadecimal)",
            description = "Bitcoin public key in hexadecimal format (compressed or uncompressed)",
            baseType = "xsd:string",
            pattern = "^(02|03)[0-9a-fA-F]{64}$|^04[0-9a-fA-F]{128}$",
            minLength = 66, // Compressed
            maxLength = 130, // Uncompressed
            examples =
                listOf(
                    "0279be667ef9dcbbac55a06295ce870b07029bfcdb2dce28d959f2815b16f81798",
                    "04678afdb0fe5548271967f1a67130b7105cd6a828e03909a67962e0ea1f61deb649f6bc3f4cef38c4f35504e51ec112de5c384df7ba0b8d578a4c702b6bf11d5f",
                ),
        )

    // ============================================================================
    // SCRIPT AND OPCODE DATATYPES
    // ============================================================================

    val SCRIPT_HEX =
        DatatypeDefinition(
            name = "ScriptHex",
            label = "Script (Hexadecimal)",
            description = "Bitcoin script bytecode in hexadecimal format",
            baseType = "xsd:string",
            pattern = "^[0-9a-fA-F]*$",
            minLength = 0,
            maxLength = null, // TODO: Check consensus.
            examples =
                listOf(
                    "76a914389ffce9cd9ae88dcc0631e88a821ffdbe9bfe2615488ac",
                    "a914b7fcead6c7c0ad61de62a06e28e23de33a8b9a3487",
                ),
        )

    val SCRIPT_TYPE =
        DatatypeDefinition(
            name = "ScriptType",
            label = "Script Type",
            description = "Standard Bitcoin script type identifier",
            baseType = "xsd:string",
            pattern = "^(P2PKH|P2SH|P2WPKH|P2WSH|P2TR|NULLDATA|MULTISIG|NONSTANDARD)$",
            examples = listOf("P2PKH", "P2SH", "P2WPKH", "P2WSH", "P2TR", "NULLDATA"),
        )

    // ============================================================================
    // NETWORK AND PROTOCOL DATATYPES
    // ============================================================================

    val NETWORK_TYPE =
        DatatypeDefinition(
            name = "NetworkType",
            label = "Network Type",
            description = "Bitcoin network identifier",
            baseType = "xsd:string",
            pattern = "^(mainnet|testnet|regtest|signet)$",
            examples = listOf("mainnet", "testnet", "regtest", "signet"),
        )

    val PROTOCOL_VERSION =
        DatatypeDefinition(
            name = "ProtocolVersion",
            label = "Protocol Version",
            description = "Bitcoin protocol version number",
            baseType = "xsd:positiveInteger",
            minInclusive = "1",
            maxInclusive = "999999999",
            examples = listOf("70015", "70016", "70017"),
        )

    val DIFFICULTY_TARGET =
        DatatypeDefinition(
            name = "DifficultyTarget",
            label = "Mining Difficulty Target",
            description = "Bitcoin mining difficulty as positive decimal number",
            baseType = "xsd:double",
            minInclusive = "1.0",
            examples = listOf("1.0", "16847561611896.0", "57119871304635.0"),
        )

    // ============================================================================
    // TIME AND SEQUENCE DATATYPES
    // ============================================================================

    val UNIX_TIMESTAMP =
        DatatypeDefinition(
            name = "UnixTimestamp",
            label = "Unix Timestamp",
            description = "Unix timestamp as seconds since epoch (January 1, 1970)",
            baseType = "xsd:nonNegativeInteger",
            minInclusive = "0",
            examples = listOf("1231006505", "1640995200"),
        )

    val LOCK_TIME =
        DatatypeDefinition(
            name = "LockTime",
            label = "Lock Time",
            description = "Transaction lock time (block height if < 500M, Unix timestamp otherwise)",
            baseType = "xsd:nonNegativeInteger",
            minInclusive = "0",
            maxInclusive = "4294967295",
            examples = listOf("0", "500000", "1640995200"),
        )

    val SEQUENCE_NUMBER =
        DatatypeDefinition(
            name = "SequenceNumber",
            label = "Sequence Number",
            description = "Transaction input sequence number for relative lock times",
            baseType = "xsd:nonNegativeInteger",
            minInclusive = "0",
            maxInclusive = "4294967295",
            examples = listOf("0", "4294967295"),
        )

    // ============================================================================
    // ALL DATATYPES REGISTRY
    // ============================================================================

    val ALL_DATATYPES =
        listOf(
            // Hash and identifier types
            SHA256_HASH,
            RIPEMD160_HASH,
            BLOCK_HEIGHT,
            // Address types
            P2PKH_ADDRESS,
            P2SH_ADDRESS,
            BECH32_ADDRESS,
            BECH32M_ADDRESS,
            // Amount types
            SATOSHI_AMOUNT,
            BTC_AMOUNT,
            TRANSACTION_FEE,
            // Cryptographic key types
            PRIVATE_KEY_WIF,
            PUBLIC_KEY_HEX,
            // Script types
            SCRIPT_HEX,
            SCRIPT_TYPE,
            // Network and protocol types
            NETWORK_TYPE,
            PROTOCOL_VERSION,
            DIFFICULTY_TARGET,
            // Time and sequence types
            UNIX_TIMESTAMP,
            LOCK_TIME,
            SEQUENCE_NUMBER,
        )

    /**
     * Get datatypes organized by category
     */
    fun getDatatypesByCategory(): Map<String, List<DatatypeDefinition>> =
        mapOf(
            "Hash and Identifiers" to listOf(SHA256_HASH, RIPEMD160_HASH, BLOCK_HEIGHT),
            "Address Types" to listOf(P2PKH_ADDRESS, P2SH_ADDRESS, BECH32_ADDRESS, BECH32M_ADDRESS),
            "Amount Types" to listOf(SATOSHI_AMOUNT, BTC_AMOUNT, TRANSACTION_FEE),
            "Cryptographic Keys" to listOf(PRIVATE_KEY_WIF, PUBLIC_KEY_HEX),
            "Script Types" to listOf(SCRIPT_HEX, SCRIPT_TYPE),
            "Network and Protocol" to listOf(NETWORK_TYPE, PROTOCOL_VERSION, DIFFICULTY_TARGET),
            "Time and Sequence" to listOf(UNIX_TIMESTAMP, LOCK_TIME, SEQUENCE_NUMBER),
        )

    /**
     * Validate a value against a datatype definition
     */
    fun validateValue(
        datatypeDefinition: DatatypeDefinition,
        value: String,
    ): ValidationResult {
        val errors = mutableListOf<String>()

        // Check pattern if specified
        datatypeDefinition.pattern?.let { pattern ->
            if (!value.matches(pattern.toRegex())) {
                errors.add("Value '$value' does not match required pattern: $pattern")
            }
        }

        // Check length constraints
        datatypeDefinition.length?.let { exactLength ->
            if (value.length != exactLength) {
                errors.add("Value '$value' must be exactly $exactLength characters long")
            }
        }

        datatypeDefinition.minLength?.let { minLen ->
            if (value.length < minLen) {
                errors.add("Value '$value' must be at least $minLen characters long")
            }
        }

        datatypeDefinition.maxLength?.let { maxLen ->
            if (value.length > maxLen) {
                errors.add("Value '$value' must be at most $maxLen characters long")
            }
        }

        // Additional validation for numeric types
        if (datatypeDefinition.baseType.contains("integer") || datatypeDefinition.baseType.contains("decimal") ||
            datatypeDefinition.baseType.contains("double")
        ) {
            try {
                val numericValue =
                    when {
                        datatypeDefinition.baseType.contains("decimal") -> value.toBigDecimal()
                        datatypeDefinition.baseType.contains("double") -> value.toDouble()
                        else -> value.toBigInteger()
                    }

                datatypeDefinition.minInclusive?.let { min ->
                    val minValue =
                        when {
                            datatypeDefinition.baseType.contains("decimal") -> min.toBigDecimal()
                            datatypeDefinition.baseType.contains("double") -> min.toDouble()
                            else -> min.toBigInteger()
                        }
                    if (numericValue.toString().toDouble() < minValue.toString().toDouble()) {
                        errors.add("Value '$value' must be >= $min")
                    }
                }

                datatypeDefinition.maxInclusive?.let { max ->
                    val maxValue =
                        when {
                            datatypeDefinition.baseType.contains("decimal") -> max.toBigDecimal()
                            datatypeDefinition.baseType.contains("double") -> max.toDouble()
                            else -> max.toBigInteger()
                        }
                    if (numericValue.toString().toDouble() > maxValue.toString().toDouble()) {
                        errors.add("Value '$value' must be <= $max")
                    }
                }
            } catch (e: NumberFormatException) {
                errors.add("Value '$value' is not a valid ${datatypeDefinition.baseType}")
            }
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            message = if (errors.isEmpty()) "Value is valid for datatype ${datatypeDefinition.name}" else "Validation errors found",
            errors = errors,
        )
    }

    /**
     * Get statistics about the defined datatypes
     */
    fun getStatistics(): String {
        val datatypesByCategory = getDatatypesByCategory()
        val totalDatatypes = ALL_DATATYPES.size

        return buildString {
            appendLine("Bitcoin Datatypes Statistics:")
            appendLine("   • Total Custom Datatypes: $totalDatatypes")
            appendLine("   • Categories:")
            datatypesByCategory.forEach { (category, datatypes) ->
                appendLine("     - $category: ${datatypes.size}")
            }
        }
    }
}
