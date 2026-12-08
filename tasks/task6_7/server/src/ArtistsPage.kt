// Task 6.7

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

        //DSL method (note that the name is ArtistTable.artistName not ArtistTable.name)
        /*val artists=ArtistTable.selectAll().orderBy(ArtistTable.artistName to SortOrder.ASC)
        val results=artists.map{row->mapOf("id" to row[ArtistTable.id], "artistName" to row[ArtistTable.artistName], "isSolo" to row[ArtistTable.isSolo], "info" to row[ArtistTable.info])}*/

        //DAO method
        val artists=Artist.all().sortedBy{it.name}

        respondTemplate("artists.peb", mapOf("artists" to artists))
    }
}
//copied from task 6.6