package com.example.theloup.data.mapper

import com.example.theloup.data.local.entity.ActivityEntity
import com.example.theloup.data.local.entity.EventEntity
import com.example.theloup.data.local.entity.ShoesEntity
import com.example.theloup.data.local.entity.WellbeingEntity
import com.example.theloup.domain.model.Activity
import com.example.theloup.domain.model.ActivityType
import com.example.theloup.domain.model.Event
import com.example.theloup.domain.model.EventType
import com.example.theloup.domain.model.LocationPoint
import com.example.theloup.domain.model.Shoes
import com.example.theloup.domain.model.Wellbeing
import org.json.JSONArray
import org.json.JSONObject
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId

// ---------- Event ----------

fun Event.toEntity() = EventEntity(
    id = id,
    title = title,
    description = description,
    epochDay = date.toEpochDay(),
    hour = time.hour,
    minute = time.minute,
    type = type.name,
    color = color
)

fun EventEntity.toDomain() = Event(
    id = id,
    title = title,
    description = description,
    date = LocalDate.ofEpochDay(epochDay),
    time = LocalTime.of(hour, minute),
    type = EventType.fromString(type),
    color = color
)

// ---------- Activity ----------

fun Activity.toEntity() = ActivityEntity(
    id = id,
    type = type.name,
    timestamp = date.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
    duration = duration,
    distance = distance,
    calories = calories,
    avgHeartRate = avgHeartRate,
    maxHeartRate = maxHeartRate,
    routeJson = route?.toJson(),
    notes = notes
)

fun ActivityEntity.toDomain() = Activity(
    id = id,
    type = ActivityType.fromString(type),
    date = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()),
    duration = duration,
    distance = distance,
    calories = calories,
    avgHeartRate = avgHeartRate,
    maxHeartRate = maxHeartRate,
    route = routeJson?.fromJson(),
    notes = notes
)

/** Простая JSON-сериализация маршрута без сторонних библиотек. */
private fun List<LocationPoint>.toJson(): String {
    val arr = JSONArray()
    forEach { p ->
        arr.put(
            JSONObject().apply {
                put("lat", p.latitude)
                put("lon", p.longitude)
                put("alt", p.altitude ?: JSONObject.NULL)
                put("ts", p.timestamp)
            }
        )
    }
    return arr.toString()
}

private fun String.fromJson(): List<LocationPoint> {
    return try {
        val arr = JSONArray(this)
        (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            LocationPoint(
                latitude = o.getDouble("lat"),
                longitude = o.getDouble("lon"),
                altitude = if (o.isNull("alt")) null else o.optDouble("alt"),
                timestamp = o.getLong("ts")
            )
        }
    } catch (e: Exception) {
        emptyList()
    }
}

// ---------- Shoes ----------

fun Shoes.toEntity() = ShoesEntity(
    id = id,
    brand = brand,
    model = model,
    purchaseEpochDay = purchaseDate.toEpochDay(),
    maxMileage = maxMileage,
    currentMileage = currentMileage,
    isActive = isActive
)

fun ShoesEntity.toDomain() = Shoes(
    id = id,
    brand = brand,
    model = model,
    purchaseDate = LocalDate.ofEpochDay(purchaseEpochDay),
    maxMileage = maxMileage,
    currentMileage = currentMileage,
    isActive = isActive
)

// ---------- Wellbeing ----------

fun Wellbeing.toEntity() = WellbeingEntity(
    epochDay = epochDay,
    sleepHours = sleepHours,
    sleepQuality = sleepQuality,
    energyLevel = energyLevel,
    stressLevel = stressLevel,
    muscleSoreness = muscleSoreness,
    hasCold = hasCold,
    hasInjury = hasInjury,
    injuryDescription = injuryDescription,
    notes = notes
)

fun WellbeingEntity.toDomain() = Wellbeing(
    epochDay = epochDay,
    sleepHours = sleepHours,
    sleepQuality = sleepQuality,
    energyLevel = energyLevel,
    stressLevel = stressLevel,
    muscleSoreness = muscleSoreness,
    hasCold = hasCold,
    hasInjury = hasInjury,
    injuryDescription = injuryDescription,
    notes = notes
)

