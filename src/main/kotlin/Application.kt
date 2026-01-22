import com.google.auth.oauth2.GoogleCredentials
import io.ktor.server.application.*
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureMonitoring()
    configureSerialization()
    configureRouting()

    val serviceAccountStream =
        this::class.java.classLoader.getResourceAsStream("serviceAccountKey.json")
            ?: throw IllegalStateException("serviceAccountKey.json not found in resources")

    val options = FirebaseOptions.builder()
        .setCredentials(GoogleCredentials.fromStream(serviceAccountStream))
        .build()

    if (FirebaseApp.getApps().isEmpty()) {
        FirebaseApp.initializeApp(options)
    }

}
