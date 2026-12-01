// Task 6.6

import io.ktor.server.pebble.*
import io.ktor.server.routing.*
import org.jetbrains.exposed.v1.jdbc.transactions.suspendTransaction
import org.jetbrains.exposed.v1.core.SortOrder
import org.jetbrains.exposed.v1.jdbc.selectAll

suspend fun RoutingCall.artistsPage() {
    suspendTransaction {
        // Write code here that acquires details of all the artists,
        // sorted by name, and then passes these details in a map
        // to respondTemplate()


        //DSL method
        /*val artists=ArtistTable.selectAll().orderBy(ArtistTable.artistName to SortOrder.ASC)
        val results=artists.map{row->mapOf("id" to row[ArtistTable.id], "artistName" to row[ArtistTable.artistName], "isSolo" to row[ArtistTable.isSolo], "info" to row[ArtistTable.info])}*/

        //DAO method (note that the name is Artist.name, not Artist.artistName)
        val artists=Artist.all().sortedBy{it.name}
        //print("type: ${Artist.all()::class.java.typeName}") //org.jetbrains.exposed.v1.jdbc.IterableExKt$mapLazy$1

        respondTemplate("artists.peb", mapOf("artists" to artists))
    }
}
//the following documentation may be useful
//https://pebbletemplates.io/wiki/guide/basic-usage/
//https://jetbrains.github.io/Exposed/api/exposed-jdbc/org.jetbrains.exposed.v1.jdbc/-query/index.html
//https://jetbrains.github.io/Exposed/api/exposed-core/org.jetbrains.exposed.v1.core/-result-row/index.html?query=class%20ResultRow
//https://jetbrains.github.io/Exposed/api/exposed-core/org.jetbrains.exposed.v1.core/-sort-order/index.html

//NB:
//using this map strategy (i.e. turning the artists structure which is a Query type into something with a normal indexer like a map) seems to be the only way to reliably access the contents of the artists query result in the template if you use the DSL
//you can print out the entire row using {{ item }} (after doing a {% for item in artists %}) but I can't find a way to retrieve the elements individually from the ResultRow object

//I think that while the queries seem a bit nicer with the DSL (more analogous to SQL) and it requires less work (lots of boilerplate needed for Artist.kt and Album.kt etc.),
//it is unfortunately probably easier to use the DAO API, especially for things like accessing one table using another (e.g. the artist member of Album is easier to use than doing a second query using the artist's database ID)
//furthermore, the map strategy is not required so passing queries to the template is much easier