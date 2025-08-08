package ontology

import org.apache.jena.datatypes.xsd.XSDDatatype
import org.apache.jena.ontology.AllValuesFromRestriction
import org.apache.jena.ontology.CardinalityRestriction
import org.apache.jena.ontology.DatatypeProperty
import org.apache.jena.ontology.HasValueRestriction
import org.apache.jena.ontology.Individual
import org.apache.jena.ontology.MaxCardinalityRestriction
import org.apache.jena.ontology.MinCardinalityRestriction
import org.apache.jena.ontology.ObjectProperty
import org.apache.jena.ontology.OntClass
import org.apache.jena.ontology.OntModel
import org.apache.jena.ontology.OntProperty
import org.apache.jena.ontology.SomeValuesFromRestriction
import org.apache.jena.rdf.model.Literal
import org.apache.jena.rdf.model.Resource
import org.apache.jena.vocabulary.XSD

@DslMarker
annotation class OntologyDSL

@OntologyDSL
class ClassBuilder(
    private val ontClass: OntClass,
) {
    fun label(
        text: String,
        language: String = "en",
    ) {
        ontClass.addLabel(text, language)
    }

    fun comment(
        text: String,
        language: String = "en",
    ) {
        ontClass.addComment(text, language)
    }

    fun superClass(superClass: OntClass) {
        ontClass.addSuperClass(superClass)
    }

    fun superClass(uri: String) {
        val model = ontClass.ontModel
        val superClass = model.getOntClass(uri) ?: model.createClass(uri)
        ontClass.addSuperClass(superClass)
    }
}

@OntologyDSL
class ObjectPropertyBuilder(
    private val property: ObjectProperty,
) {
    fun label(
        text: String,
        language: String = "en",
    ) {
        property.addLabel(text, language)
    }

    fun comment(
        text: String,
        language: String = "en",
    ) {
        property.addComment(text, language)
    }

    fun domain(domainClass: OntClass) {
        property.addDomain(domainClass)
    }

    fun domain(uri: String) {
        val model = property.ontModel
        val domainClass = model.getOntClass(uri) ?: model.createClass(uri)
        property.addDomain(domainClass)
    }

    fun range(rangeClass: OntClass) {
        property.addRange(rangeClass)
    }

    fun range(uri: String) {
        val model = property.ontModel
        val rangeClass = model.getOntClass(uri) ?: model.createClass(uri)
        property.addRange(rangeClass)
    }

    fun inverse(inverseProperty: ObjectProperty) {
        property.addInverseOf(inverseProperty)
    }

    fun functional() {
        property.convertToFunctionalProperty()
    }

    fun inverseFunctional() {
        property.convertToInverseFunctionalProperty()
    }

    fun transitive() {
        property.convertToTransitiveProperty()
    }

    fun symmetric() {
        property.convertToSymmetricProperty()
    }
}

@OntologyDSL
class DatatypePropertyBuilder(
    private val property: DatatypeProperty,
) {
    fun label(
        text: String,
        language: String = "en",
    ) {
        property.addLabel(text, language)
    }

    fun comment(
        text: String,
        language: String = "en",
    ) {
        property.addComment(text, language)
    }

    fun domain(domainClass: OntClass) {
        property.addDomain(domainClass)
    }

    fun domain(uri: String) {
        val model = property.ontModel
        val domainClass = model.getOntClass(uri) ?: model.createClass(uri)
        property.addDomain(domainClass)
    }

    fun range(datatype: Resource) {
        property.addRange(datatype)
    }

    fun stringRange() {
        property.addRange(XSD.xstring)
    }

    fun integerRange() {
        property.addRange(XSD.integer)
    }

    fun doubleRange() {
        property.addRange(XSD.xdouble)
    }

    fun decimalRange() {
        property.addRange(XSD.decimal)
    }

    fun dateTimeRange() {
        property.addRange(XSD.dateTime)
    }

    fun booleanRange() {
        property.addRange(XSD.xboolean)
    }

    fun functional() {
        property.convertToFunctionalProperty()
    }
}

@OntologyDSL
class IndividualBuilder(
    private val individual: Individual,
) {
    fun label(
        text: String,
        language: String = "en",
    ) {
        individual.addLabel(text, language)
    }

    fun comment(
        text: String,
        language: String = "en",
    ) {
        individual.addComment(text, language)
    }

    fun type(ontClass: OntClass) {
        individual.addOntClass(ontClass)
    }

    fun type(uri: String) {
        val model = individual.ontModel
        val ontClass = model.getOntClass(uri) ?: model.createClass(uri)
        individual.addOntClass(ontClass)
    }

    fun property(
        property: ObjectProperty,
        value: Individual,
    ) {
        individual.addProperty(property, value)
    }

    fun property(
        property: ObjectProperty,
        value: Resource,
    ) {
        individual.addProperty(property, value)
    }

    fun property(
        property: DatatypeProperty,
        value: String,
    ) {
        individual.addProperty(property, value)
    }

    fun property(
        property: DatatypeProperty,
        value: Int,
    ) {
        individual.addProperty(property, individual.ontModel.createTypedLiteral(value))
    }

    fun property(
        property: DatatypeProperty,
        value: Double,
    ) {
        individual.addProperty(property, individual.ontModel.createTypedLiteral(value))
    }

    fun property(
        property: DatatypeProperty,
        value: Boolean,
    ) {
        individual.addProperty(property, individual.ontModel.createTypedLiteral(value))
    }

    fun property(
        property: DatatypeProperty,
        value: Literal,
    ) {
        individual.addProperty(property, value)
    }

    fun typedProperty(
        property: DatatypeProperty,
        value: String,
        datatype: XSDDatatype,
    ) {
        individual.addProperty(property, individual.ontModel.createTypedLiteral(value, datatype))
    }
}

@OntologyDSL
class RestrictionBuilder(
    private val model: OntModel,
) {
    fun someValuesFrom(
        property: OntProperty,
        valueClass: OntClass,
    ): SomeValuesFromRestriction = model.createSomeValuesFromRestriction(null, property, valueClass)

    fun allValuesFrom(
        property: OntProperty,
        valueClass: OntClass,
    ): AllValuesFromRestriction = model.createAllValuesFromRestriction(null, property, valueClass)

    fun hasValue(
        property: OntProperty,
        value: Resource,
    ): HasValueRestriction = model.createHasValueRestriction(null, property, value)

    fun minCardinality(
        property: OntProperty,
        cardinality: Int,
    ): MinCardinalityRestriction = model.createMinCardinalityRestriction(null, property, cardinality)

    fun maxCardinality(
        property: OntProperty,
        cardinality: Int,
    ): MaxCardinalityRestriction = model.createMaxCardinalityRestriction(null, property, cardinality)

    fun exactCardinality(
        property: OntProperty,
        cardinality: Int,
    ): CardinalityRestriction = model.createCardinalityRestriction(null, property, cardinality)
}

fun OntModel.createClass(
    uri: String,
    init: ClassBuilder.() -> Unit,
): OntClass {
    val ontClass = createClass(uri)
    ClassBuilder(ontClass).init()
    return ontClass
}

fun OntModel.createObjectProperty(
    uri: String,
    init: ObjectPropertyBuilder.() -> Unit,
): ObjectProperty {
    val property = createObjectProperty(uri)
    ObjectPropertyBuilder(property).init()
    return property
}

fun OntModel.createDatatypeProperty(
    uri: String,
    init: DatatypePropertyBuilder.() -> Unit,
): DatatypeProperty {
    val property = createDatatypeProperty(uri)
    DatatypePropertyBuilder(property).init()
    return property
}

fun OntModel.createIndividual(
    uri: String,
    ontClass: OntClass? = null,
    init: IndividualBuilder.() -> Unit,
): Individual {
    val individual =
        if (ontClass != null) {
            ontClass.createIndividual(uri)
        } else {
            createIndividual(uri, null)
        }
    IndividualBuilder(individual).init()
    return individual
}

fun OntModel.restrictions(init: RestrictionBuilder.() -> Unit): RestrictionBuilder {
    val builder = RestrictionBuilder(this)
    builder.init()
    return builder
}

fun OntClass.addRestriction(restriction: OntClass) {
    addSuperClass(restriction)
}
