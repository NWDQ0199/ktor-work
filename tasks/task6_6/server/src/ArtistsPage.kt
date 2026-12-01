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
        val results=artists.map{ row ->
            mapOf("id" to row[ArtistTable.id], "artistName" to row[ArtistTable.artistName], "isSolo" to row[ArtistTable.isSolo], "info" to row[ArtistTable.info])
        }*/

        //DAO method (note that the name is Artist.name, not Artist.artistName)
        val artists=Artist.all().sortedBy{it.name}
        val results=artists.map{ row ->
            mapOf("id" to row.id, "artistName" to row.name, "isSolo" to row.isSolo, "info" to row.info)
        }


        //NB:
        //using this map strategy (i.e. turning the artists structure which is a Query type into something with a normal indexer like a map) seems to be the only way to reliably access the contents of the artists query result
        //you can print out the entire row using {{ item }} (after doing a {% for item in artists %}) but I can't find a way to retrieve the elements individually from the ResultRow object
        respondTemplate("artists.peb", mapOf("artists" to results))
    }
}
//the following documentation may be useful
//https://pebbletemplates.io/wiki/guide/basic-usage/
//https://jetbrains.github.io/Exposed/api/exposed-jdbc/org.jetbrains.exposed.v1.jdbc/-query/index.html
//https://jetbrains.github.io/Exposed/api/exposed-core/org.jetbrains.exposed.v1.core/-result-row/index.html?query=class%20ResultRow
//https://jetbrains.github.io/Exposed/api/exposed-core/org.jetbrains.exposed.v1.core/-sort-order/index.html