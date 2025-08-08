package ontology

import org.apache.jena.ontology.DatatypeProperty
import org.apache.jena.ontology.Individual
import org.apache.jena.ontology.ObjectProperty
import org.apache.jena.ontology.OntClass
import org.apache.jena.ontology.OntModel
import org.apache.jena.query.QueryExecution
import org.apache.jena.query.QueryExecutionFactory
import org.apache.jena.query.QueryFactory
import org.apache.jena.query.ResultSet
import org.apache.jena.rdf.model.Model
import org.apache.jena.rdf.model.Statement
import org.apache.jena.util.iterator.ExtendedIterator

fun <T> ExtendedIterator<T>.forEach(action: (T) -> Unit) {
    while (hasNext()) {
        action(next())
    }
    close()
}

fun <T> ExtendedIterator<T>.count(): Int {
    var count = 0
    while (hasNext()) {
        next()
        count++
    }
    close()
    return count
}

fun <T, R> ExtendedIterator<T>.map(transform: (T) -> R): List<R> {
    val list = mutableListOf<R>()
    while (hasNext()) {
        list.add(transform(next()))
    }
    close()
    return list
}

fun <T> ExtendedIterator<T>.take(n: Int): List<T> {
    val list = mutableListOf<T>()
    var count = 0
    while (hasNext() && count < n) {
        list.add(next())
        count++
    }
    close()
    return list
}

fun <T> ExtendedIterator<T>.filter(predicate: (T) -> Boolean): List<T> {
    val list = mutableListOf<T>()
    while (hasNext()) {
        val item = next()
        if (predicate(item)) {
            list.add(item)
        }
    }
    close()
    return list
}

fun OntModel.classCount(): Int = listClasses().count()

fun OntModel.objectPropertyCount(): Int = listObjectProperties().count()

fun OntModel.datatypePropertyCount(): Int = listDatatypeProperties().count()

fun OntModel.individualCount(): Int = listIndividuals().count()

fun OntModel.allClasses(): List<OntClass> = listClasses().toList()

fun OntModel.allObjectProperties(): List<ObjectProperty> = listObjectProperties().toList()

fun OntModel.allDatatypeProperties(): List<DatatypeProperty> = listDatatypeProperties().toList()

fun OntModel.allIndividuals(): List<Individual> = listIndividuals().toList()

fun OntModel.allStatements(): List<Statement> = listStatements().toList()

fun OntModel.forEachClass(action: (OntClass) -> Unit) = listClasses().forEach(action)

fun OntModel.forEachObjectProperty(action: (ObjectProperty) -> Unit) = listObjectProperties().forEach(action)

fun OntModel.forEachDatatypeProperty(action: (DatatypeProperty) -> Unit) = listDatatypeProperties().forEach(action)

fun OntModel.forEachIndividual(action: (Individual) -> Unit) = listIndividuals().forEach(action)

fun OntModel.forEachStatement(action: (Statement) -> Unit) = listStatements().forEach(action)

fun OntModel.executeSelect(sparqlQuery: String): ResultSet {
    val query = QueryFactory.create(sparqlQuery)
    return QueryExecutionFactory.create(query, this).use { qexec ->
        qexec.execSelect()
    }
}

fun OntModel.executeConstruct(sparqlQuery: String): Model {
    val query = QueryFactory.create(sparqlQuery)
    return QueryExecutionFactory.create(query, this).use { qexec ->
        qexec.execConstruct()
    }
}

fun OntModel.executeAsk(sparqlQuery: String): Boolean {
    val query = QueryFactory.create(sparqlQuery)
    return QueryExecutionFactory.create(query, this).use { qexec ->
        qexec.execAsk()
    }
}

fun OntModel.executeQuery(
    sparqlQuery: String,
    action: (QueryExecution) -> Unit,
) {
    val query = QueryFactory.create(sparqlQuery)
    QueryExecutionFactory.create(query, this).use(action)
}

fun ResultSet.toList(): List<String> {
    val results = mutableListOf<String>()
    while (hasNext()) {
        results.add(nextSolution().toString())
    }
    return results
}

fun ResultSet.forEach(action: (String) -> Unit) {
    while (hasNext()) {
        action(nextSolution().toString())
    }
}

inline fun <T> query(
    sparqlQuery: String,
    model: OntModel,
    block: (QueryExecution) -> T,
): T {
    val query = QueryFactory.create(sparqlQuery)
    return QueryExecutionFactory.create(query, model).use(block)
}
