package bitcoin

/**
 * Bitcoin Ontology Namespace Definition
 *
 * Defines the namespace URI and prefix used throughout the Bitcoin ontology,
 * following OWL2 best practices for namespace management.
 */
object BitcoinNamespace {
    /** The base URI for all Bitcoin ontology concepts */
    const val URI = "https://localhost#"

    /** The preferred prefix for the Bitcoin namespace */
    const val PREFIX = "btc"

    /** Helper function to create full URIs for Bitcoin concepts */
    fun uri(localName: String): String = "$URI$localName"
}
