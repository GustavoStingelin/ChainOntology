import bitcoin.BitcoinNamespace
import bitcoin.BitcoinOntology

/**
 * Bitcoin Ontology Demo
 *
 * This program demonstrates the human-readable Bitcoin ontology by:
 * 1. Creating a comprehensive Bitcoin knowledge graph
 * 2. Running example queries to show relationships
 * 3. Validating the ontology structure
 * 4. Exporting to multiple formats for different use cases
 */

fun main() {
    printWelcomeMessage()

    // Create the Bitcoin knowledge graph
    println("🔨 Building Bitcoin ontology...")
    val ontology = BitcoinOntology()
    println("✅ Bitcoin ontology created successfully!\n")

    // Demonstrate the ontology with meaningful queries
    runBitcoinQueries(ontology)

    // Validate and analyze the ontology
    validateBitcoinOntology(ontology)

    // Show what the reasoning engine discovered
    ontology.printInferredStatements()

    // Export the ontology in formats optimized for different use cases
    exportBitcoinOntology(ontology)

    println("\n🎉 Bitcoin Ontology Knowledge Graph Complete!")
    println("   The ontology is now ready for querying, analysis, and integration.")
}

/**
 * Print a welcoming introduction to the Bitcoin ontology
 */
fun printWelcomeMessage() {
    println(
        """
        ╔══════════════════════════════════════════════════════════════════════════════════╗
        ║                          🚀 Bitcoin Knowledge Graph 🚀                           ║
        ║                                                                                  ║
        ║  This program creates a human-readable ontology that captures the essential      ║
        ║  concepts, relationships, and examples from the Bitcoin ecosystem.               ║
        ╚══════════════════════════════════════════════════════════════════════════════════╝
        """.trimIndent(),
    )

    println("\n📋 System Information:")
    println("   • Apache Jena Version: 5.5.0")
    println("   • Java Version: ${System.getProperty("java.version")}")
    println("   • Bitcoin Namespace: ${BitcoinNamespace.URI}")
}

/**
 * Run example queries that demonstrate Bitcoin concepts and relationships
 */
fun runBitcoinQueries(ontology: BitcoinOntology) {
    println("🔍 Running example queries to demonstrate the knowledge graph...\n")

    // Query 1: Find all Bitcoin consensus rules
    val consensusQuery =
        """
        PREFIX btc: <${BitcoinNamespace.URI}>
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        
        SELECT ?rule ?label ?comment
        WHERE {
            ?rule a btc:ConsensusRule .
            OPTIONAL { ?rule rdfs:label ?label }
            OPTIONAL { ?rule rdfs:comment ?comment }
        }
        ORDER BY ?label
        """.trimIndent()

    println("📜 Query: What are the key Bitcoin consensus rules?")
    ontology.printQueryResults(consensusQuery)

    // Query 2: Find cryptographic relationships
    val cryptoQuery =
        """
        PREFIX btc: <${BitcoinNamespace.URI}>
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        
        SELECT ?crypto ?label ?secures
        WHERE {
            ?crypto a btc:Cryptography .
            ?crypto rdfs:label ?label .
            OPTIONAL { ?crypto btc:secures ?secures }
        }
        ORDER BY ?label
        """.trimIndent()

    println("🔐 Query: How do cryptographic primitives secure Bitcoin?")
    ontology.printQueryResults(cryptoQuery)

    // Query 3: Find block relationships
    val blockQuery =
        """
        PREFIX btc: <${BitcoinNamespace.URI}>
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        
        SELECT ?block ?label ?height ?hash
        WHERE {
            ?block a btc:Block .
            ?block rdfs:label ?label .
            OPTIONAL { ?block btc:hasHeight ?height }
            OPTIONAL { ?block btc:hasHash ?hash }
        }
        ORDER BY ?height
        """.trimIndent()

    println("🧱 Query: What are the famous blocks in our knowledge graph?")
    ontology.printQueryResults(blockQuery)
}

/**
 * Validate the Bitcoin ontology and print comprehensive statistics
 */
fun validateBitcoinOntology(ontology: BitcoinOntology) {
    println("🔍 Validating Bitcoin ontology structure and content...\n")

    // Check if the ontology is logically consistent
    val isValid = ontology.printModelValidity()

    // Print detailed statistics about the knowledge graph
    ontology.printStatistics()

    if (isValid) {
        println("\n✨ The Bitcoin ontology passed all validation checks!")
    } else {
        println("\n⚠️  The Bitcoin ontology has validation issues that should be addressed.")
    }
}

/**
 * Export the Bitcoin ontology in multiple formats for different use cases
 */
fun exportBitcoinOntology(ontology: BitcoinOntology) {
    println("\n💾 Exporting Bitcoin ontology in multiple formats...\n")

    val exports =
        listOf(
            ExportFormat(
                filename = "bitcoin_ontology.rdf",
                format = "RDF/XML",
                description = "W3C standard XML - best for formal validation and legacy systems",
            ),
            ExportFormat(
                filename = "bitcoin_ontology.ttl",
                format = "TURTLE",
                description = "Human-readable text - best for documentation and version control",
            ),
            ExportFormat(
                filename = "bitcoin_ontology.jsonld",
                format = "JSON-LD",
                description = "Modern web standard - best for APIs and JavaScript applications",
            ),
            ExportFormat(
                filename = "bitcoin_ontology.nt",
                format = "N-TRIPLES",
                description = "Simple triples format - best for streaming and large datasets",
            ),
        )

    exports.forEach { export ->
        println("📁 ${export.format}: ${export.description}")
        ontology.saveToFile(export.filename, export.format)
        println()
    }
}

/**
 * Data class to organize export format information
 */
data class ExportFormat(
    val filename: String,
    val format: String,
    val description: String,
)
