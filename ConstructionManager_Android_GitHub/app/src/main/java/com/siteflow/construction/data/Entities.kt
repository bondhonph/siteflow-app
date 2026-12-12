package com.siteflow.construction.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val name: String,
    val role: String,
    val email: String,
    val assignedProject: String = "",
    val routePlan: String = ""
)

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val siteName: String,
    val location: String,
    val workType: String,
    val staffAssigned: String
)

@Entity(tableName = "stock")
data class StockEntity(
    @PrimaryKey val id: String,
    val name: String,
    val quantity: Int,
    val site: String,
    val status: String,
    val photoUri: String = ""
)

@Entity(tableName = "delivery")
data class DeliveryEntity(
    @PrimaryKey val vehicleNo: String,
    val driverName: String,
    val supplier: String,
    val projectId: String,
    val status: String,
    val photoUri: String = ""
)

@Entity(tableName = "subcontractors")
data class SubcontractorEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val mobile: String,
    val payment: Double,
    val work: String,
    val projectId: String
)

@Entity(tableName = "finance")
data class FinanceEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val staffId: String,
    val cashInHand: Double,
    val notes: String,
    val profitLoss: Double
)

@Entity(tableName = "meetings")
data class MeetingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val date: String,
    val notes: String,
    val projectId: String
)

@Entity(tableName = "location_logs")
data class LocationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val staffId: String,
    val lat: Double,
    val lng: Double,
    val timestamp: String
)
