package educa.iesam.karamon.marvelapp.core.serialization

import com.google.gson.Gson
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

class KotlinJsonSerializer<T>(private val serializer: KSerializer<T>,
                              private val json: Json = Json {ignoreUnknownKeys = true}) : JsonSerializer<T> {
    override fun toJson(obj: T): String = json.encodeToString(serializer,obj)

    override fun fromJson(json: String): T = this.json.decodeFromString(serializer,json)
}